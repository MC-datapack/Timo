import argparse
import hashlib
import json
import os
import re
import shutil
import subprocess
import sys
import time
import urllib.request
import zipfile

from pathlib import Path
from datetime import datetime

MANIFEST = (
    "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json"
)

ROOT = Path(__file__).parent.resolve()
TEMP = ROOT / "_temp"
RESULTS = ROOT / "Results"
PROGRESS = RESULTS / "progress.log"
RESOURCE_ROOT = (Path(__file__).parent.parent.resolve() / "src" / "main" / "resources")

START_DATE = "2017-10-25"
USE_1_20 = "2023-05-03"


def download(url, target):
    target.parent.mkdir(parents=True, exist_ok=True)

    request = urllib.request.Request(url, headers={"User-Agent": "Minecraft-Datapack-Tester/1.0"})

    with urllib.request.urlopen(request, timeout=60) as response:
        target.write_bytes(response.read())


def log(message):
    print(message, flush=True)

    RESULTS.mkdir(exist_ok=True)

    with PROGRESS.open("a", encoding="utf-8") as f:
        f.write(f"[{datetime.now().isoformat()}] {message}\n")


def getVersions():
    data = json.loads(urllib.request.urlopen(MANIFEST).read())

    versions = []

    for version in data["versions"]:
        if version["type"] not in ("release", "snapshot"):
            continue

        if version["releaseTime"][:10] < START_DATE:
            continue

        versions.append(version)

    return versions

def getReleases():
    data = json.loads(urllib.request.urlopen(MANIFEST).read())

    versions = []

    for version in data["versions"]:
        if not version["type"] == "release":
            continue

        if version["releaseTime"][:10] < START_DATE:
            continue

        versions.append(version)

    return versions

def getJava():
    try:
        result = subprocess.run(["java", "-version"], capture_output=True, text=True)

        output = result.stderr + result.stdout

        match = re.search(
            r'version "(\d+)',
            output
        )

        if match:
            return int(match.group(1))

    except FileNotFoundError:
        pass

    raise RuntimeError("Java was not found")


def installDatapack(source, world):
    target = world / "datapacks"
    target.mkdir(parents=True, exist_ok=True)

    if source.is_file() and source.suffix.lower() == ".zip":
        if not zipfile.is_zipfile(source):
            raise ValueError("Not a zip file.")

        shutil.copy2(source, target / source.name)

    elif source.is_dir():
        shutil.copytree(source, target / source.name, dirs_exist_ok=True)

    else:
        raise ValueError("Enter a Data Pack folder or a zip file.")

instances = 0

def createProperties(server_dir):
    global instances
    properties = {
        "level-name": "world",
        "level-type": "minecraft:normal",
        "server-port": str(25575 - instances),
        "online-mode": "false",
        "enable-command-block": "false",
        "spawn-protection": "0",
        "max-players": "1",
        "view-distance": "2",
        "simulation-distance": "2",
        "difficulty": "peaceful",
        "gamemode": "survival",
        "generate-structures": "false",
        "motd": "Automated Datapack Test",
        "enable-rcon": "false",
        "white-list": "false"
    }

    with (server_dir / "server.properties").open("w", encoding="utf-8") as f:
        for key, value in properties.items():
            f.write(f"{key}={value}\n")
    instances += 1

def parseRelease(version):
    match = re.fullmatch(
        r"(\d+)\.(\d+)(?:\.(\d+))?",
        version
    )

    if not match:
        return None

    return tuple(
        int(x) if x is not None else 0
        for x in match.groups()
    )

def snapshotNumber(version):
    match = re.fullmatch(
        r"(\d{2})w(\d{2})([a-z])",
        version
    )

    if not match:
        return None

    return (
        int(match.group(1)),
        int(match.group(2)),
        match.group(3)
    )

def getVersionData(v):
    data = json.loads(urllib.request.urlopen(MANIFEST).read())

    for version in data["versions"]:
        if version["id"] == v:
            return version

    return None


def selectDatapack(version):
    versionData = getVersionData(version)
    snapshot = snapshotNumber(version)

    if snapshot:
        if versionData["releaseTime"] >= USE_1_20:
            folder = "1.20"
        else:
            year, week, letter = snapshot

            if (23, 3, "a") <= (year, week, letter) <= (23, 5, "a"):
                folder = "23w03a"

            elif (23, 12, "a") <= (year, week, letter) <= (23, 14, "a"):
                folder = "23w12a"

            elif (23, 16, "a") <= (year, week, letter) <= (23, 17, "a"):
                folder = "23w16a"

            else:
                snapshot_date = versionData["releaseTime"]

                future_releases = [
                    v for v in all_versions
                    if v["type"] == "release"
                       and v["releaseTime"] >= snapshot_date
                ]

                if not future_releases:
                    folder = "1.20"
                else:
                    next_release = min(
                        future_releases,
                        key=lambda v: v["releaseTime"]
                    )

                    return selectDatapack(next_release["id"])

    else:
        release = parseRelease(version)

        if release is None:
            return None

        if versionData["releaseTime"] >= USE_1_20:
            folder = "1.20"
        elif release >= (1, 19, 4):
            folder = "1.19.4"
        elif release >= (1, 19, 0):
            folder = "1.19"
        elif release >= (1, 18, 2):
            folder = "1.18.2"
        elif release >= (1, 18, 0):
            folder = "1.18"
        elif release >= (1, 17, 0):
            folder = "1.17"
        elif release >= (1, 16, 2):
            folder = "1.16.2"
        elif release >= (1, 16, 0):
            folder = "1.16"
        elif release >= (1, 15, 0):
            folder = "1.15"
        elif release >= (1, 14, 0):
            folder = "1.14"
        elif release >= (1, 13, 0):
            folder = "1.13"
        else:
            return None

    path = RESOURCE_ROOT / folder

    if not path.is_dir():
        raise FileNotFoundError(
            f"Data-Pack-Ordner fehlt: {path}"
        )

    if not (path / "pack.mcmeta").is_file():
        raise FileNotFoundError(
            f"pack.mcmeta fehlt in: {path}"
        )

    return path

def runVersion(version):
    version_id = version["id"]

    log(f"START: {version_id}")

    server_dir = TEMP / version_id
    server_dir.mkdir(parents=True, exist_ok=True)

    try:
        datapack = selectDatapack(version_id)

        if datapack is None:
            log(f"SKIPPED: No Data Pack for {version_id}")
            return

        log(
            f"Used Data Pack: {datapack.name} "
            f"for Minecraft {version_id}"
        )

        metadata_file = server_dir / "version.json"

        download(version["url"], metadata_file)

        metadata = json.loads(
            metadata_file.read_text(encoding="utf-8")
        )

        server_info = metadata.get("downloads", {}).get("server")

        if not server_info:
            log(f"NOT AVAILABLE: {version_id} - No server jar file")
            return

        jar = server_dir / "server.jar"

        download(server_info["url"], jar)

        expected = server_info.get("sha1")

        if expected:
            actual = hashlib.sha1(jar.read_bytes()).hexdigest()

            if actual != expected:
                raise RuntimeError("SHA1-Prüfung fehlgeschlagen.")

        world = server_dir / "world"

        installDatapack(datapack, world)
        createProperties(server_dir)

        # Die EULA muss vorher ausdrücklich akzeptiert worden sein.
        (server_dir / "eula.txt").write_text("eula=true\n", encoding="utf-8")

        console_log = server_dir / "console.log"
        latest_log = server_dir / "logs" / "latest.log"

        command = [
            "java",
            "-Xms512M",
            "-Xmx2G",
            "-jar",
            "server.jar",
            "nogui"
        ]

        with console_log.open("w", encoding="utf-8") as output:
            process = subprocess.Popen(
                command,
                cwd=server_dir,
                stdin=subprocess.PIPE,
                stdout=output,
                stderr=subprocess.STDOUT,
                text=True
            )

            start = time.time()
            loaded = False

            while time.time() - start < 1000:
                if process.poll() is not None:
                    break

                if latest_log.exists():
                    content = latest_log.read_text(
                        encoding="utf-8",
                        errors="replace"
                    )

                    if "Done (" in content:
                        loaded = True
                        break

                time.sleep(2)

            if loaded:
                log(f"World loaded: {version_id}")

                process.stdin.write("save-all flush\n")
                process.stdin.flush()

                time.sleep(3)

                process.stdin.write("stop\n")
                process.stdin.flush()

                try:
                    process.wait(timeout=90)
                except subprocess.TimeoutExpired:
                    process.kill()
                    process.wait()

            else:
                log(f"Timeout/Error during starting: {version_id}")

                if process.poll() is None:
                    process.kill()
                    process.wait()

        # Nur die Logs dauerhaft behalten.
        version_result = RESULTS / version_id
        version_result.mkdir(parents=True, exist_ok=True)

        if latest_log.exists():
            shutil.copy2(latest_log, version_result / "latest.log")

        if console_log.exists():
            shutil.copy2(console_log, version_result / "console.log")

        status = "SUCCESS" if loaded else "ERROR"
        log(f"{status}: {version_id}")

    except Exception as error:
        log(f"ERROR: {version_id}: {error}")

    finally:
        shutil.rmtree(server_dir, ignore_errors=True)


def main():
    parser = argparse.ArgumentParser()

    parser.add_argument(
        "--accept-eula",
        action="store_true",
        help="Minecraft EULA was read and accepted"
    )

    RESULTS.mkdir(exist_ok=True)
    TEMP.mkdir(exist_ok=True)

    java_major = getJava()

    log(f"Java-Version: {java_major}")
    log("Minecraft version manifest...")

    snapshots = input("Should snapshots be included?: ")

    versions = getVersions() if snapshots == 1 else getReleases()

    log(f"Versions found: {len(versions)}")

    completed = set()

    if PROGRESS.exists():
        content = PROGRESS.read_text(encoding="utf-8", errors="replace")

        for line in content.splitlines():
            match = re.search(
                r"(?:SUCCESS|ERROR|NOT AVAILABLE): ([^ ]+)",
                line
            )

            if match:
                completed.add(match.group(1))

    for version in reversed(versions):
        if version["id"] in completed:
            continue

        runVersion(version)

    log("All tests completed.")

    shutil.rmtree(TEMP, ignore_errors=True)
if __name__ == "__main__":
    main()