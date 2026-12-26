package github.mcdatapack.minecraft;

import com.google.common.collect.ImmutableMap;
import github.mcdatapack.minecraft.api.*;

import java.util.*;

public class Main {
    public static final OverlayAccess.Overlay VILLAGE_AND_PILLAGE = new OverlayAccess.MinecraftVersionOverlay("1.14");
    public static final OverlayAccess.Overlay BEES = new OverlayAccess.MinecraftVersionOverlay("1.15");
    public static final OverlayAccess.Overlay NETHER = new OverlayAccess.MinecraftVersionOverlay("1.16");
    public static final OverlayAccess.Overlay DIMENSIONS = new OverlayAccess.MinecraftVersionOverlay("1.16.2");
    public static final OverlayAccess.Overlay DEEPSLATE = new OverlayAccess.MinecraftVersionOverlay("1.17");
    public static final OverlayAccess.Overlay FEATURES = new OverlayAccess.MinecraftVersionOverlay("1.18");
    public static final OverlayAccess.Overlay TAGS = new OverlayAccess.MinecraftVersionOverlay("1.18.2");
    public static final OverlayAccess.Overlay STRUCTURE = new OverlayAccess.MinecraftVersionOverlay("1.19");
    public static final OverlayAccess.Overlay ARMOR_TRIM = new OverlayAccess.MinecraftVersionOverlay("23w03a");
    public static final OverlayAccess.Overlay CHERRY = new OverlayAccess.MinecraftVersionOverlay("1.19.4");
    public static final OverlayAccess.Overlay SNIFFER = new OverlayAccess.MinecraftVersionOverlay("23w12a");
    public static final OverlayAccess.Overlay CAMEL = new OverlayAccess.DataPackVersionOverlay(15);
    public static final OverlayAccess.Overlay BREEZE = new OverlayAccess.DataPackVersionOverlay(24);
    public static final OverlayAccess.Overlay ARMADILLO = new OverlayAccess.DataPackVersionOverlay(27);
    public static final OverlayAccess.Overlay BOGGED = new OverlayAccess.DataPackVersionOverlay(32);
    public static final OverlayAccess.Overlay TRICKY_TRIALS = new OverlayAccess.DataPackVersionOverlay(42);
    public static final OverlayAccess.Overlay WOLF_VARIANTS = new OverlayAccess.DataPackVersionOverlay(34);
    public static final OverlayAccess.Overlay BREEZE_ROD = new OverlayAccess.DataPackVersionOverlay(35);
    public static final OverlayAccess.Overlay PALE_OAK = new OverlayAccess.DataPackVersionOverlay(56);
    public static final OverlayAccess.Overlay PALE_GARDEN = new OverlayAccess.DataPackVersionOverlay(58);
    public static final OverlayAccess.Overlay PIG_VARIANTS = new OverlayAccess.DataPackVersionOverlay(62);
    public static final OverlayAccess.Overlay COW_VARIANTS = new OverlayAccess.DataPackVersionOverlay(65);
    public static final OverlayAccess.Overlay CHICKEN_VARIANTS = new OverlayAccess.DataPackVersionOverlay(66);
    public static final OverlayAccess.Overlay HAPPY_GHAST = new OverlayAccess.DataPackVersionOverlay(72);
    public static final OverlayAccess.Overlay SHELF = new OverlayAccess.DataPackVersionOverlay(82);
    public static final OverlayAccess.Overlay COPPER_TORCH = new OverlayAccess.DataPackVersionOverlay(83);
    public static final OverlayAccess.Overlay SPEAR = new OverlayAccess.DataPackVersionOverlay(89);
    public static final OverlayAccess.Overlay PARCHED = new OverlayAccess.DataPackVersionOverlay(92);
    public static final OverlayAccess.Overlay FLOWER_FEATURE_REMOVED = new OverlayAccess.DataPackVersionOverlay(101);
    public static final OverlayAccess.Overlay SULFUR = new OverlayAccess.DataPackVersionOverlay(102);
    public static final OverlayAccess.Overlay POPLAR = new OverlayAccess.DataPackVersionOverlay(108);
    public static final OverlayAccess.Overlay CAMPS = new OverlayAccess.DataPackVersionOverlay(115);
    public static final OverlayAccess.Overlay FROSTBITE = new OverlayAccess.DataPackVersionOverlay(123);
    public static final OverlayAccess.Overlay SOULSHALE = new OverlayAccess.DataPackVersionOverlay(126);

    public static void main(String[] args) {
        Generator generator = new Generator(new OverlayAccess.MinecraftVersionOverlay("1.13"), new OverlayAccess.DataPackVersionOverlay(125));
        generator.registerOverlay(VILLAGE_AND_PILLAGE);
        generator.registerOverlay(BEES);
        generator.registerOverlay(NETHER);
        generator.registerOverlay(DIMENSIONS);
        generator.registerOverlay(DEEPSLATE);
        generator.registerOverlay(FEATURES);
        generator.registerOverlay(TAGS);
        generator.registerOverlay(STRUCTURE);
        generator.registerOverlay(ARMOR_TRIM);
        generator.registerOverlay(CHERRY);
        generator.registerOverlay(SNIFFER);
        generator.registerOverlay(new OverlayAccess.MinecraftVersionOverlay("23w16a"));
        generator.registerOverlay(CAMEL);
        generator.registerOverlay(BREEZE);
        generator.registerOverlay(ARMADILLO);
        generator.registerOverlay(BOGGED);
        generator.registerOverlay(WOLF_VARIANTS);
        generator.registerOverlay(BREEZE_ROD);
        generator.registerOverlay(TRICKY_TRIALS);
        generator.registerOverlay(new OverlayAccess.DataPackVersionOverlay(46));//enchanted chance number provider changes
        generator.registerOverlay(new OverlayAccess.DataPackVersionOverlay(51));//sheep color handle change
        generator.registerOverlay(PALE_OAK);
        generator.registerOverlay(PALE_GARDEN);
        generator.registerOverlay(PIG_VARIANTS);
        generator.registerOverlay(COW_VARIANTS);
        generator.registerOverlay(CHICKEN_VARIANTS);
        generator.registerOverlay(HAPPY_GHAST);
        generator.registerOverlay(SHELF);
        generator.registerOverlay(COPPER_TORCH);
        generator.registerOverlay(new OverlayAccess.DataPackVersionOverlay(83));//id change of Iron Chain
        generator.registerOverlay(SPEAR);
        generator.registerOverlay(PARCHED);
        generator.registerOverlay(FLOWER_FEATURE_REMOVED);
        generator.registerOverlay(new OverlayAccess.DataPackVersionOverlay(103));
        generator.registerOverlay(SULFUR);
        generator.registerOverlay(POPLAR);
        generator.registerOverlay(CAMPS);
        generator.registerOverlay(FROSTBITE);
        generator.registerOverlay(SOULSHALE);
        Recipes.generateRecipes(generator);
        Tags.generateTags(generator);
        DimensionTypes.generateDimensionTypes(generator);
        Dimensions.generateDimensions(generator);
        Biomes.generateBiomes(generator);
        PlacedFeatures.generatePlacedFeatures(generator);
        ConfiguredFeatures.generateConfiguredFeatures(generator);
        NbtFileCopiers.copyNbtFiles(generator);
        Structures.generateStructures(generator);
        TemplatePools.generateTemplatePools(generator);
        StructureSets.generateStructureSets(generator);
        NoiseSettings.generateNoiseSettings(generator);
        Functions.generateFunctions(generator);
        LootTables.generateChestLootTables(generator);
        LootTables.generateArchaeologyLootTables(generator);
        LootTables.generateBlockLootTables(generator);
        LootTables.generateGameplayLootTables(generator);
        LootTables.generateEntityLootTables(generator);
        Advancements.generateAdvancements(generator);
        Portals.generatePortals(generator);
        ProcessorLists.generateProcessorLists(generator);
        generator.generate();
    }

    public static final Map<String, String> MOB_HEAD_TEXTURES = ImmutableMap.<String, String>builder()
            .put("allay", "https://textures.minecraft.net/texture/e50294a1747310f104124c6373cc639b712baa57b7d926297b645188b7bb9ab9")
            .put("armadillo", "https://textures.minecraft.net/texture/9852b33ba294f560090752d113fe728cbc7dd042029a38d5382d65a2146068b7")
            .put("axolotl_lucy", "https://textures.minecraft.net/texture/5c138f401c67fc2e1e387d9c90a9691772ee486e8ddbf2ed375fc8348746f936")
            .put("axolotl_wild", "https://textures.minecraft.net/texture/4d7efe02012cf31ae2708e7d7df079726575c7ee8504328175fe544708187dce")
            .put("axolotl_gold", "https://textures.minecraft.net/texture/7f80cc1492e44668cccdb40178c3a6689e8dfc0d234e98553fb7debc26fcaeac")
            .put("axolotl_cyan", "https://textures.minecraft.net/texture/e1c2d0c3b96ad45b466388e028b247aafe36b26b12c411ecb72e9b50ea21e52c")
            .put("axolotl_blue", "https://textures.minecraft.net/texture/19c92e5bf394e645ed7f84122aefb2b7672e2ac056722cd1bad21f1f19969d39")
            .put("bat", "https://textures.minecraft.net/texture/3eb588dcd0bb57ce6ddab8e3afb6fd4330064eaac01b61a8e9769f0476f52f50")
            .put("bee", "https://textures.minecraft.net/texture/59ac16f296b461d05ea0785d477033e527358b4f30c266aa02f020157ffca736")
            .put("bee_pollinated", "https://textures.minecraft.net/texture/b727d0ab03f5cd022f8705d3f7f133ca4920eae8e1e47b5074433a137e691e4e")
            .put("bee_angry", "https://textures.minecraft.net/texture/e400223f1fa54741d421d7e8046409d5f3e15c7f4364b1b739940208f3b686d4")
            .put("bee_angry_pollinated", "https://textures.minecraft.net/texture/e6b74e052b74288799ba6d9f35c5d0221cf8b04331547ec2f68d73597ae2c9b")
            .put("blaze", "https://textures.minecraft.net/texture/c12ad61443c85c87eb9e8d874d8f871e99a73099bb99a27162588d4c5287310e")
            .put("bogged", "https://textures.minecraft.net/texture/a3b9003ba2d05562c75119b8a62185c67130e9282f7acbac4bc2824c21eb95d9")
            .put("breeze", "https://textures.minecraft.net/texture/a275728af7e6a29c88125b675a39d88ae9919bb61fdc200337fed6ab0c49d65c")
            .put("camel", "https://textures.minecraft.net/texture/ba4c95bfa0b61722255389141b505cf1a38bad9b0ef543de619f0cc9221ed974")
            .put("camel_husk", "https://textures.minecraft.net/texture/3bd7a92a6f67b7500d16c4e12f28058ec2859311556ba03be2d1f581170f2db6")
            .put("cat_tabby", "https://textures.minecraft.net/texture/de28d30db3f8c3fe50ca4f26f3075e36f003ae8028135a8cd692f24c9a98ae1b")
            .put("cat_tuxedo", "https://textures.minecraft.net/texture/4fd10c8e75f67398c47587d25fc146f311c053cc5d0aeab8790bce36ee88f5f8")
            .put("cat_red", "https://textures.minecraft.net/texture/2113dbd3c6a078a17b4edb78ce07d836c38dace5027d4b0a83fd60e7ca7a0fcb")
            .put("cat_siamese", "https://textures.minecraft.net/texture/d5b3f8ca4b3a555ccb3d194449808b4c9d783327197800d4d65974cc685af2ea")
            .put("cat_british_shorthair", "https://textures.minecraft.net/texture/5389e0d5d3e81f84b570e2978244b3a73e5a22bcdb6874b44ef5d0f66ca24eec")
            .put("cat_calico", "https://textures.minecraft.net/texture/340097271bb680fe981e859e8ba93fea28b813b1042bd277ea3329bec493eef3")
            .put("cat_persian", "https://textures.minecraft.net/texture/ff40c746260ef91c96b27159795e87191ae7ce3d5f767bf8c74faad9689af25d")
            .put("cat_ragdoll", "https://textures.minecraft.net/texture/dc7a45d25889e3fdf7797cb258e26d4e94f5bc13eef00795dafef2e83e0ab511")
            .put("cat_white", "https://textures.minecraft.net/texture/21d15ac9558e98b89aca89d3819503f1c5256c2197dd3c34df5aac4d72e7fbed")
            .put("cat_jellie", "https://textures.minecraft.net/texture/a0db41376ca57df10fcb1539e86654eecfd36d3fe75e8176885e93185df280a5")
            .put("cat_black", "https://textures.minecraft.net/texture/22c1e81ff03e82a3e71e0cd5fbec607e11361089aa47f290d46c8a2c07460d92")
            .put("cave_spider", "https://textures.minecraft.net/texture/3e855380b542dd222659978a9677764f9537e79a6c50505811201b85704eb705")
            .put("chicken", "https://textures.minecraft.net/texture/3ad3dd0083faa69a062f9ad81418f5a596180bf1592e4b8d1303b230b64bc79e")
            .put("chicken_cold", "https://textures.minecraft.net/texture/a911fcd8b226a98f8b6d605ff27a88ed97230bb71678e4a00669095d69d3f2b4")
            .put("chicken_warm", "https://textures.minecraft.net/texture/58c231bf464f9a6c6786a22a4d119ea5e5057624c5a391470d35fa2b6ffa5183")
            .put("cod", "https://textures.minecraft.net/texture/f246e19b32cf784549447e07b96072e1f656d78e93ccca5637485e6749734652")
            .put("copper_golem", "https://textures.minecraft.net/texture/248e0f9eb24a10600729438dd99997839e1a99e276d76e32fd434bdb5f54296c")
            .put("copper_golem_exposed", "https://textures.minecraft.net/texture/2db1c445b80ab9b4c91fca7c8ca36d04be6baf5e2507ba1b416160b8925a8953")
            .put("copper_golem_weathered", "https://textures.minecraft.net/texture/34e85b52e378d39c667b80448e53ebff488c5f06cae3aea00d9570bd6cc32a99")
            .put("copper_golem_oxidized", "https://textures.minecraft.net/texture/f1bf24ae8895bfdb9d0e75fe4d415d76f994dc7a5ff368d94149d7659c396a1b")
            .put("cow", "https://textures.minecraft.net/texture/5cc04c81f781b46db142a15eb23b06e21b8a3c5627d0e8e70e61fe09ee372f54")
            .put("cow_cold", "https://textures.minecraft.net/texture/4bf682fa1ecb633d83e164b38059f1c58480fae5ceeaa87c9348c29e0a121578")
            .put("cow_warm", "https://textures.minecraft.net/texture/37eeb49335e03fe7911295075d6ae1e8a9b091fc6c4896fd2ccec8359c10b006")
            .put("charged_creeper", "https://textures.minecraft.net/texture/471f59e3f95fd0b99f966061bd37ec41abde74321930fd44d52854cb40d3d123")
            .put("dolphin", "https://textures.minecraft.net/texture/8e9688b950d880b55b7aa2cfcd76e5a0fa94aac6d16f78e833f7443ea29fed3")
            .put("donkey", "https://textures.minecraft.net/texture/cac790740da65162cd3a06cf1fa869790e724163066d349dbd24349afacfbcab")
            .put("drowned", "https://textures.minecraft.net/texture/c3f7ccf61dbc3f9fe9a6333cde0c0e14399eb2eea71d34cf223b3ace22051")
            .put("elder_guardian", "https://textures.minecraft.net/texture/30f868caf19cf2124f0fef98e6b8773d27fbf42d93aab06b22ee033b2aee6447")
            .put("enderman", "https://textures.minecraft.net/texture/7a59bb0a7a32965b3d90d8eafa899d1835f424509eadd4e6b709ada50b9cf")
            .put("endermite", "https://textures.minecraft.net/texture/8c6b65c22b4465ba6793b2195cd5084ce83b88dca6e55eb9484540acd7352a50")
            .put("evoker", "https://textures.minecraft.net/texture/390fbd88f659d3963c68cbbcb7c7121d8195a8be65bbd2bf1257d1f69bccc0c7")
            .put("fox", "https://textures.minecraft.net/texture/d7e0043111bc57090856259155571c7906e707046df041b8b572704c451fcd82")
            .put("fox_snow", "https://textures.minecraft.net/texture/41436377eb4c4b4e39fb0e1ed8899fb61ee1814a9169b8d08729ef01dc85d1ba")
            .put("frog_cold", "https://textures.minecraft.net/texture/27bcccc125a4110434a85c40ada039d050f14ef7db34a3444067310f8ce69606")
            .put("frog_temperate", "https://textures.minecraft.net/texture/1f3e29dd947a177895f6121d2331b65ac3f896fda4bdd1151491e40b804952a7")
            .put("frog_warm", "https://textures.minecraft.net/texture/1e9312b5b2bab9ad51ea4b6a407d6d390bb5043408757b976a7556898ac43de0")
            .put("frostbite", "https://textures.minecraft.net/texture/1adafe4302217749a85c29755804daa62c081f2ec73b2923ffe9cd16a8781240")
            .put("ghast", "https://textures.minecraft.net/texture/c53de31a2d0041a6ef75bf7a6c8468464db1aaa6201ebb1a6013edb2245c7607")
            .put("glow_squid", "https://textures.minecraft.net/texture/57327ee11812b764c7ade70b282cce4c58e635b2015244081d1490543da7280e")
            .put("goat", "https://textures.minecraft.net/texture/a662336d8ae092407e58f7cc80d20f20e7650357a454ce16e3307619a0110648")
            .put("guardian", "https://textures.minecraft.net/texture/e2ba34416670454b1a20496f80b9398529f49003fc613eb930248ea9b5d1a391")
            .put("happy_ghast", "https://textures.minecraft.net/texture/a1a36cb93d01675c4622dd5c8d872110911ec12c372e89afa8ba03862867f6fb")
            .put("happy_ghast_white_harness", "https://textures.minecraft.net/texture/3b9ac30826af2b635cfadb07eee809fb325ab08fa159e868b95c407f0c718f52")
            .put("happy_ghast_light_gray_harness", "https://textures.minecraft.net/texture/78695e14a56326356c1903a61c2696ff76eca3c472f5845cd772317f968872bd")
            .put("happy_ghast_gray_harness", "https://textures.minecraft.net/texture/75445cb01f12fb0e04217f3fdc5176ba5b8e24946bcef041de704d75835ae5c3")
            .put("happy_ghast_black_harness", "https://textures.minecraft.net/texture/7daee8834188fec1c32e1f62c1485ff972ea9b771693424e012b6ab8a071351a")
            .put("happy_ghast_brown_harness", "https://textures.minecraft.net/texture/f7e12a5959992ce153ced236aa6732396531834d00f283bce1952d04f3591d99")
            .put("happy_ghast_red_harness", "https://textures.minecraft.net/texture/4ec7c9026b0519be2affd1325b6359ea8d94650cf3d46a1e2508dd1df6433cb5")
            .put("happy_ghast_orange_harness", "https://textures.minecraft.net/texture/4814b3377675bc1dea3c4c266cd55eddc72e8a419a2cbdb85a66e3ac4f3cb287")
            .put("happy_ghast_yellow_harness", "https://textures.minecraft.net/texture/c7db5e25d634c4135f39ad34114528f0846afce98b71fa78674a611116806b7c")
            .put("happy_ghast_lime_harness", "https://textures.minecraft.net/texture/24b5a472dce93505d4a4401a74ce29ecee88e326428bc103cbad4d939abed1b")
            .put("happy_ghast_green_harness", "https://textures.minecraft.net/texture/9d702698fdb853310034e901d3beacaf812469cef50a46a99f0fd4b1ae146462")
            .put("happy_ghast_cyan_harness", "https://textures.minecraft.net/texture/d0c0e865365dcd027760771663568effdc711f7812464e0f2bf4ebfc27ad6adf")
            .put("happy_ghast_light_blue_harness", "https://textures.minecraft.net/texture/da5c7cd5ae9c50a8aebe9bbcdb46cf573a32bfd37e5376c10caecb40bfd460da")
            .put("happy_ghast_blue_harness", "https://textures.minecraft.net/texture/9b7ef609aa327f88fd6dd23a5815d32d1c279ebf21481ab55340dd01b2c4bcf0")
            .put("happy_ghast_purple_harness", "https://textures.minecraft.net/texture/a22cd1cc53b167a690a34011cdccf648c793300297ed81d41e91c17d6833179")
            .put("happy_ghast_magenta_harness", "https://textures.minecraft.net/texture/78733ddaed10a110afb6859f4a222039d2ef292d224d7904ed8b38a15fc9dd0d")
            .put("happy_ghast_pink_harness", "https://textures.minecraft.net/texture/ec79f9082f6abeed975074443be8c8a79ea1060d61094ff79a04989340430624")
            .put("hoglin", "https://textures.minecraft.net/texture/9bb9bc0f01dbd762a08d9e77c08069ed7c95364aa30ca1072208561b730e8d75")
            .put("horse_white", "https://textures.minecraft.net/texture/c7bc61609730f2cb010268fab0821bd47352699750a150599f21c3fc4e92591a")
            .put("horse_creamy", "https://textures.minecraft.net/texture/42a0d54cc071267d6bfd5f523f8c89dcfdc5e805fabbb76010cb3befa465aa94")
            .put("horse_chestnut", "https://textures.minecraft.net/texture/6c8720d1f552693b40a9a33afa41cef06afd142833bed9fa5b887e88f05f49fa")
            .put("horse_brown", "https://textures.minecraft.net/texture/6771800770cb4e814a3d91186fcd795ec82e06102ff7c1ee4e5c380102a0c70f")
            .put("horse_black", "https://textures.minecraft.net/texture/6723fa5be6ac2292a72230f5fd7ab663493bd8f7e64816424dc5bf24f133890c")
            .put("horse_gray", "https://textures.minecraft.net/texture/c25986102181083fb317bc5712f7104daa5a3e889264dfebb9159f6e08bac90c")
            .put("horse_dark_brown", "https://textures.minecraft.net/texture/7f2341aaa0c82c22bbc207063e319291097c539adad9aa913eb8001b11aa59da")
            .put("husk", "https://textures.minecraft.net/texture/7338318bc91a36cd5ab6aa885c9a4ee2bdacdaa5c66b2a99dfb0a560983f2480")
            .put("illusioner", "https://textures.minecraft.net/texture/d382701c67d6c54c907558891dc176225112518771e061c5d8bd918479e6bdd8")
            .put("iron_golem", "https://textures.minecraft.net/texture/fe7c0719fabe116dce605199bcadc69a538860864ef15706983ff662822d9fe3")
            .put("llama_creamy", "https://textures.minecraft.net/texture/4d67fd4bff293269cb908974dca83c33485e435ed5a8e1dbd6521c61687140")
            .put("llama_white", "https://textures.minecraft.net/texture/80277e6b3d9f7819efc7da4b42745f7ab9a63ba8f36d6b84a7a250c6d1a358eb")
            .put("llama_brown", "https://textures.minecraft.net/texture/c2b1ecff77ffe3b503c30a548eb23a1a08fa26fd67cdff389855d74921368")
            .put("llama_gray", "https://textures.minecraft.net/texture/cf24e56fd9ffd7133da6d1f3e2f455952b1da462686f753c597ee82299a")
            .put("magma_cube", "https://textures.minecraft.net/texture/b81718d4984847a4ad3ec081a4ebffd183743239aecab60322138a72609812c3")
            .put("mooshroom_red", "https://textures.minecraft.net/texture/da80606e82c642f141587733e3180ae57f646442c9fffd4e5997457e34311a29")
            .put("mooshroom_brown", "https://textures.minecraft.net/texture/7e6466302a5ab4398b4e477349808e5d9402ea3ad8fc42e2446e4bed0a5ed5e")
            .put("mule", "https://textures.minecraft.net/texture/41c224a1031be434d25ae1885bf4ff400c9894c69bfef56a49354c5625c0c09c")
            .put("nautilus", "https://textures.minecraft.net/texture/3bb340dd3302615348de5162fe1670b9c5c9c616cd92d2de9d8398cb33e842ae")
            .put("ocelot", "https://textures.minecraft.net/texture/9175cc43ea8ae20168a1f170810b4da4d9b4ebd3c9976e9fc22e9f995c3cbc3c")
            .put("panda_aggressive", "https://textures.minecraft.net/texture/e546e436d166b17f0521bd8538ea13cd6ee3b5df102eb32e3e425cb285d44063")
            .put("panda_lazy", "https://textures.minecraft.net/texture/587f1f5db2e24df4daaed4685d6aee5deb7cdd029630f0079c1f8e1f9741acfd")
            .put("panda_playful", "https://textures.minecraft.net/texture/8cadd4bf3c4cace916680e1fef90b5d16ad6643951725668ba6b4996b69ca140")
            .put("panda_worried", "https://textures.minecraft.net/texture/fb86fd1bf8cbce23bc08fb90691717611addc85ab823b7714aec98a5660eff15")
            .put("panda_brown", "https://textures.minecraft.net/texture/1d5f6d6126728671b44c1c775f99617424e33611b5d31ad2acff2804eb96eb06")
            .put("panda_weak", "https://textures.minecraft.net/texture/59df47e015d5c1c68d72be11bb656380fc6db533aab38941a91b1d3d5e396497")
            .put("panda_normal", "https://textures.minecraft.net/texture/59df47e015d5c1c68d72be11bb656380fc6db533aab38941a91b1d3d5e396497")
            .put("parched", "https://textures.minecraft.net/texture/24aeceff5f26dd8413c5c03547c234ac03108d187af0b9cd834a8ce12598591c")
            .put("parrot_red", "https://textures.minecraft.net/texture/40a3d47f54e71a58bf8f57c5253fb2d213f4f55bb7934a19104bfb94edc76eaa")
            .put("parrot_blue", "https://textures.minecraft.net/texture/b94bd3fcf4d46354ede8fef73126dbcab52b301a1c8c23b6cdfc12d612b61bea")
            .put("parrot_green", "https://textures.minecraft.net/texture/6a1dc33115232f800825cac9e3d9ed03fc18ae553c25b8059513000c59e354fe")
            .put("parrot_light_blue", "https://textures.minecraft.net/texture/7268ce37be8507ed67e3d40b617e2d72f66f9d20b106efb08e6ba041f9b9ef10")
            .put("parrot_gray", "https://textures.minecraft.net/texture/71be723aa17393d99daddc119c98b2c79c54b35debe05c7138edeb8d0256dc46")
            .put("phantom", "https://textures.minecraft.net/texture/7e95153ec23284b283f00d19d29756f244313a061b70ac03b97d236ee57bd982")
            .put("pig", "https://textures.minecraft.net/texture/41ee7681adf00067f04bf42611c97641075a44ae2b1c0381d5ac6b3246211bfe")
            .put("pig_cold", "https://textures.minecraft.net/texture/ba18d4043cd6c903866788914fd534315281af9f259e34837e3e175e545c2ede")
            .put("pig_warm", "https://textures.minecraft.net/texture/7beba1a2d56e84f8e51fed6659f2cb7c14fed43859af584737897bf70c039475")
            .put("piglin_brute", "https://textures.minecraft.net/texture/6488799c83ecb29452ceba89c3c0099219274ce5b2bfb8ad0b3ea4c65fac4630")
            .put("pillager", "https://textures.minecraft.net/texture/c225f0b49c5295048a409c9c601cca79aa8eb52aff5e2033ebb865f4367ef43e")
            .put("polar_bear", "https://textures.minecraft.net/texture/cd8702911e616c0d32fbe778d195f21ecce9025bcbd09151e3d97af3192aa7ec")
            .put("pufferfish", "https://textures.minecraft.net/texture/e2733d5da59c82eaf310b382aff40bd513c44354dbbabfe14b066a556810a7f9")
            .put("rabbit_toast", "https://textures.minecraft.net/texture/51a57c3d0a9b10e13f66df74200cb8a6d484c672226812d74e25f6c027410616")
            .put("rabbit_brown", "https://textures.minecraft.net/texture/cfd4f86cf7473fbae93b1e090489b64c0be126c7bb16ffc88c002447d5c72795")
            .put("rabbit_white", "https://textures.minecraft.net/texture/9542d7160987148a5d8e20e469bd9b3c2a3946c7fb5923f55b9beae99185f")
            .put("rabbit_black", "https://textures.minecraft.net/texture/b2b425ff2a236ab19cc9397195db40f8f185b191c40bf44b26e95eac9fb5efa3")
            .put("rabbit_black_and_white", "https://textures.minecraft.net/texture/35f72a2195ebf4117c5056cfe2b7357ec5bf832ede1856a7773ee42a0d0fb3f0")
            .put("rabbit_gold", "https://textures.minecraft.net/texture/767b722656fdeec39974d3395c5e18b47c5e237bce5bbced9b7553aa14b54587")
            .put("rabbit_salt_and_pepper", "https://textures.minecraft.net/texture/9238519ff39815b16c4062823e43161ffaac96894fe088b018e6a24c26e181ec")
            .put("rabbit_killer_bunny", "https://textures.minecraft.net/texture/71dd767929ef2fd2d43e86e8744c4b0d810853471201f2dfa18f96a67de56e2f")
            .put("ravager", "https://textures.minecraft.net/texture/eb4db2986140e251e32e70ed08c8a081720313ce257632be1ef94a0737394db")
            .put("salmon", "https://textures.minecraft.net/texture/791d9e69b795da4eaacfcf7350dfe8ae367fed833556706e040339dd7fe0240a")
            .put("shulker", "https://textures.minecraft.net/texture/fb9e6af6b819f3d90e67ce2e7059fbef31da2aa953d35e3454f1021fa912efde")
            .put("silverfish", "https://textures.minecraft.net/texture/f25e9fae371664de1a800c84d025124abb8f15111807c8bc1ab9126aacbd4f95")
            .put("skeleton_horse", "https://textures.minecraft.net/texture/6e226705bd2a9e7bb8d6b0f4daa969b9e12d4ae5c66da693bb5f4a4a1e6aa296")
            .put("slime", "https://textures.minecraft.net/texture/c06424ec7a196b15f9ad5733a36a6d1f2e6a0d42ffce1e1508f90f312ac4caed")
            .put("sniffer", "https://textures.minecraft.net/texture/c84a7e7fe197b7e7419b51d46cc233551b9ec899de1afe7f653e4f8fb26a686e")
            .put("snow_golem", "https://textures.minecraft.net/texture/caa3e17ef1b29a4b87fa43dee1db12c41fd39aa387fa13af2a079b5b378fde8b")
            .put("spider", "https://textures.minecraft.net/texture/de28e6629b6ed1da94d4a818761612c36fb3a6813c4b63fb9fea5076415f3f0c")
            .put("squid", "https://textures.minecraft.net/texture/8351b7d9a4f36cfe31fd59d8c900e419a135144105e7a981caa5a168dcff325b")
            .put("stray", "https://textures.minecraft.net/texture/592b5597085e35db53d9bda008cae72b2f00cd7d4cd8dc69ff174a55b689e6e")
            .put("strider", "https://textures.minecraft.net/texture/9c40fad1c11de9e6422b405426e9b97907f35bce345e3758604d3e7be7df884")
            .put("strider_cold", "https://textures.minecraft.net/texture/2713085a57527e45459c38faa7bb91cabb381df31cf2bf79d67a07156b6c2309")
            .put("sulfur_cube", "https://textures.minecraft.net/texture/ca9570cd1dc43c1e83f36cc4995665513dc2405dad241d2114249e8da976fc3d")
            .put("tadpole", "https://textures.minecraft.net/texture/3daf1653b5f59b5ec5a3f79609cb4233579fef07e693b61749e0900149edf563")
            .put("trader_llama_creamy", "https://textures.minecraft.net/texture/e89a2eb17705fe7154ab041e5c76a08d41546a31ba20ea3060e3ec8edc10412c")
            .put("trader_llama_white", "https://textures.minecraft.net/texture/7087a556d4ffa95ecd2844f350dc43e254e5d535fa596f540d7e77fa67df4696")
            .put("trader_llama_brown", "https://textures.minecraft.net/texture/8424780b3c5c5351cf49fb5bf41fcb289491df6c430683c84d7846188db4f84d")
            .put("trader_llama_gray", "https://textures.minecraft.net/texture/be4d8a0bc15f239921efd8be3480ba77a98ee7d9ce00728c0d733f0a2d614d16")
            .put("tropical_fish", "https://textures.minecraft.net/texture/34a0c84dc3c090df7bafc4367a9fc6c8520da2f73efffb80e934d1189eadac41")
            .put("turtle", "https://textures.minecraft.net/texture/304931200ad460b650a190e8d41227c3999fbeb933b51ca49fd9e5920d1f8e7d")
            .put("vex", "https://textures.minecraft.net/texture/b9538f2830c4dea6996ed744785504e32e0e20d8663edab6b0222f2c022077bd")
            .put("vex_charge", "https://textures.minecraft.net/texture/4a4e518e16e4b5c114acbd9c61cd18292da9ef60550a4fcae27d39ae293e477a")
            .put("villager_armorer", "https://textures.minecraft.net/texture/1ef627f566ac0a7828bad93e9e4b9643d99a928a13d5f977bf441e40db1336bf")
            .put("villager_butcher", "https://textures.minecraft.net/texture/a1bad64185e04bf1dafe3da84933d02545ea4a63221a10d0f07759179112bdc2")
            .put("villager_cartographer", "https://textures.minecraft.net/texture/e3aecfbe801cf32b5d1b0b1f6680049666158678c53f4a651fc83e0df9d3738b")
            .put("villager_cleric", "https://textures.minecraft.net/texture/5b9e582e2f9b89d556e79c4697f706b1dd4929ecae3c07ee90bf1d5be319bf6f")
            .put("villager_farmer", "https://textures.minecraft.net/texture/d9272d03cda6290e4d925a7e850a745e711fe5760f6f06f93d92b8f8c739db07")
            .put("villager_fisherman", "https://textures.minecraft.net/texture/d189fb4acd15d73ff2a58a88df0466ad9f4c154a2008e5c6265d5c2f07d39376")
            .put("villager_fletcher", "https://textures.minecraft.net/texture/bf611f12e18ce44a57238eef1cae03cd9f730a7a45e0ec248f14ce84e9c48056")
            .put("villager_leatherworker", "https://textures.minecraft.net/texture/ae0e9591e11aaef4c2c51d9ac69514e340485defcc2c12c38cd12386c2ec6b78")
            .put("villager_librarian", "https://textures.minecraft.net/texture/cdcaa574babb40ee0fa83f2fd5ea20cff31ffa272fe113588ceee469682128e7")
            .put("villager_mason", "https://textures.minecraft.net/texture/ae0e9591e11aaef4c2c51d9ac69514e340485defcc2c12c38cd12386c2ec6b78")
            .put("villager_nitwit", "https://textures.minecraft.net/texture/ae0e9591e11aaef4c2c51d9ac69514e340485defcc2c12c38cd12386c2ec6b78")
            .put("villager_none", "https://textures.minecraft.net/texture/ae0e9591e11aaef4c2c51d9ac69514e340485defcc2c12c38cd12386c2ec6b78")
            .put("villager_shepherd", "https://textures.minecraft.net/texture/2abf4e9154ac9271941c733eacc62dc9fc0a6dc1b5d67c78ca98afb5cb1be9b2")
            .put("villager_toolsmith", "https://textures.minecraft.net/texture/ae0e9591e11aaef4c2c51d9ac69514e340485defcc2c12c38cd12386c2ec6b78")
            .put("villager_weaponsmith", "https://textures.minecraft.net/texture/8476ffa410bbe7fa70909965a125f4a4e9a4fb1ce1b8b3c34bfb73aaffd4ce43")
            .put("vindicator", "https://textures.minecraft.net/texture/2dabafde27ee12b09865047aff6f183fdb64e04dae1c00ccbde04ad93dcc6c95")
            .put("wandering_trader", "https://textures.minecraft.net/texture/5f1379a82290d7abe1efaabbc70710ff2ec02dd34ade386bc00c930c461cf932")
            .put("warden", "https://textures.minecraft.net/texture/b2f3879b737127485eb35ddee748d06cf914b193d97753ae34e92230842831fb")
            .put("witch", "https://textures.minecraft.net/texture/a520f12c63c7912186c4be4e30c33c5acaec0db0b6abd836d517d74a62275d4b")
            .put("wither", "https://textures.minecraft.net/texture/eda10828f63b7ecdefd767b3245fbdaa13c3ec0c6b13774f1ee8d307c034c383")
            .put("wither_projectile", "https://textures.minecraft.net/texture/b37c5814a92f8ec0f6ae9933abe9542e165190768e760478543aebeed4027c27")
            .put("wither_blue_projectile", "https://textures.minecraft.net/texture/d3682b06203b9de4c28541071a26cdc340dd25d4c372b7023ec2f412021d62f7")
            .put("wolf_ashen", "https://textures.minecraft.net/texture/72384c5cf18948b83a89548dba5a9945edeefc5e9654c5d6d38ae10a5d502e75")
            .put("wolf_ashen_angry", "https://textures.minecraft.net/texture/7cbc3066d31c439035038fd6875d5dbeec3968c1b8006ffbfb5f674d76c89cde")
            .put("wolf_black", "https://textures.minecraft.net/texture/c5a66a42b25f822a7e16a2187528d1a2e294a01d9f850671b94c95742bb4916e")
            .put("wolf_black_angry", "https://textures.minecraft.net/texture/a5ed47ded2708b13d92eb50fb68e8c1e11b39a0cd45b39372eead872c49eeaeb")
            .put("wolf_chestnut", "https://textures.minecraft.net/texture/cb9b0d48442204ff6fd39fa074167118e9c066cde3888977d0f6036e1d8a69ee")
            .put("wolf_chestnut_angry", "https://textures.minecraft.net/texture/284b28f232b14a59b6cb7757323974ea502b1bcb984dea30093ec21ed2ade312")
            .put("wolf_pale", "https://textures.minecraft.net/texture/1ee33c2dc07d76b4f03e66427a08cba2e8179d075ae64b9ce150aa4209c5af39")
            .put("wolf_pale_angry", "https://textures.minecraft.net/texture/6887a42787900e6716fa462fbad8deb5526b94398797414f03f6013ef885a1db")
            .put("wolf_rusty", "https://textures.minecraft.net/texture/23455f6048a68098cd27634e3146c81c8269aeefcf0aff91cc976efa0baa1146")
            .put("wolf_rusty_angry", "https://textures.minecraft.net/texture/d1f1c32e5258f3d8f8d181fb30df61e0693e55d538a13eeabdf6300f38083adc")
            .put("wolf_snowy", "https://textures.minecraft.net/texture/4ecadab50aa8d41fa9b369a2f84f97456be7900b220ece3b95e8a00968660d5")
            .put("wolf_snowy_angry", "https://textures.minecraft.net/texture/52b7c286c230826b29e7fd37f2573b9015c422bc38feb14d9a317c6855ada3f6")
            .put("wolf_spotted", "https://textures.minecraft.net/texture/573b9a6431af26bcb31826eb6fd9f4b35b947ba5882c6e4aa93588633f7b8d9d")
            .put("wolf_spotted_angry", "https://textures.minecraft.net/texture/1786b739348aa8502ea185dfb14bf5ab01e29e082d1feb8613b3fe93e0debd8e")
            .put("wolf_striped", "https://textures.minecraft.net/texture/7fc52fb3cdfc6aeb00e67c1b7a59d8d320df44656c7af6824b13ca60792aa7d7")
            .put("wolf_striped_angry", "https://textures.minecraft.net/texture/8d60c25488b06727669a6915d1dadaa9a7d2831b460bee30e5da407874705001")
            .put("wolf_woods", "https://textures.minecraft.net/texture/8d12ab17647b69c9421769572ac674de199124c284b9ed1f65a285c38cd2a504")
            .put("wolf_woods_angry", "https://textures.minecraft.net/texture/530583dba8ea614305db010babdc5bb44e9a2003311b399d8965e772dd0191fb")
            .put("zoglin", "https://textures.minecraft.net/texture/2e3493a956bfd7588ed1a8ea858759667659d58100cbecd6d96ccc0ca9b36923")
            .put("zombie_horse", "https://textures.minecraft.net/texture/6618ffbe1cfa2058fe80a065f70c128c225a1e0bc9deaf8b38b0395443f40909")
            .put("zombie_nautilus", "https://textures.minecraft.net/texture/fd9a933376da44c3391307cb9f4cf03f16f3a54f495fd5a11bad8a373f9d5720")
            .put("zombie_nautilus_warm", "https://textures.minecraft.net/texture/6be2501def94543110ccc6cebc4deac7ef1eff32a62f0e3177b30b1fe880595c")
            .put("zombie_villager_armorer", "https://textures.minecraft.net/texture/c8679e034767d518660d9416dc5eaf319d697682ac40c886e3c2bc8dfa1de1d")
            .put("zombie_villager_butcher", "https://textures.minecraft.net/texture/9cce8d6ce4124cec3e84a852e70f50293f244ddc9ee8578f7d6d8929e16bad69")
            .put("zombie_villager_cartographer", "https://textures.minecraft.net/texture/e60800b01012e963e7c20c8ba14b70a0264d146a850deffbca7bfe512f4cb23d")
            .put("zombie_villager_cleric", "https://textures.minecraft.net/texture/2958578be0e12172734a78242dab14964abc85ab9b596361f7c5daf8f14a0feb")
            .put("zombie_villager_farmer", "https://textures.minecraft.net/texture/f77d415f9baa4fa4b5e058f5b81bf7f003b0a2c90a4831e53a7dbc09841c5511")
            .put("zombie_villager_fisherman", "https://textures.minecraft.net/texture/6905d53fe4faeb0b315a6878c9ab81b4be52c31cd478c027f0d7ece9f6da8914")
            .put("zombie_villager_fletcher", "https://textures.minecraft.net/texture/2ea26ac0e25498adada4ecea58bb4e76da32d5ca2de307efe5e4218fb7c5ef89")
            .put("zombie_villager_leatherworker", "https://textures.minecraft.net/texture/fb552c90f212e855d12255d5cd62ed38b9cd7e30e73f0ea779d1764330e69264")
            .put("zombie_villager_librarian", "https://textures.minecraft.net/texture/62211a1f409cca4249c70d20ca80399fa4844ea417458be988cc21eb4797375e")
            .put("zombie_villager_mason", "https://textures.minecraft.net/texture/fb552c90f212e855d12255d5cd62ed38b9cd7e30e73f0ea779d1764330e69264")
            .put("zombie_villager_nitwit", "https://textures.minecraft.net/texture/fb552c90f212e855d12255d5cd62ed38b9cd7e30e73f0ea779d1764330e69264")
            .put("zombie_villager_none", "https://textures.minecraft.net/texture/fb552c90f212e855d12255d5cd62ed38b9cd7e30e73f0ea779d1764330e69264")
            .put("zombie_villager_shepherd", "https://textures.minecraft.net/texture/691391bef3a46ef267d3b7171086ba4c8d17f2a6b0f83fa2ac30efe914b7c249")
            .put("zombie_villager_toolsmith", "https://textures.minecraft.net/texture/fb552c90f212e855d12255d5cd62ed38b9cd7e30e73f0ea779d1764330e69264")
            .put("zombie_villager_weaponsmith", "https://textures.minecraft.net/texture/4370894b5cc305d87aa08c3b4b08587db68ff29e7a3ef354cad6abca50e5528b")
            .put("zombified_piglin", "https://textures.minecraft.net/texture/2df03128b002a70708d6825ed6cf54ddf694b3766d78d5649030b1cb8b34c6fa")
            .put("sheep_black", "https://textures.minecraft.net/texture/13335e8065c7b5dfea58d3df7474f396af4fa0a2ba52a3c9b7fba68319271c91")
            .put("sheep_blue", "https://textures.minecraft.net/texture/740e277da6c398b749a32f9d080f1cf4c4ef3f1f20dd9e5f422509e7ff593c0")
            .put("sheep_brown", "https://textures.minecraft.net/texture/3128d086bc81669fc2255bb22cadc66a0f5ed70885e84c32d37c1b484db35901")
            .put("sheep_cyan", "https://textures.minecraft.net/texture/5d42fcbcaf9d48f73ffb0c3c36f34b4643295f6daa6cc74ab9d242ed5aa5636")
            .put("sheep_gray", "https://textures.minecraft.net/texture/3fafecf0603b2dcd7984d252586069895db9aa78e1841bd554b19508dcf967a1")
            .put("sheep_green", "https://textures.minecraft.net/texture/9ea887eae4b07636e9e2f906609b00ab8d9b86b74728b819ff6f376583ea139")
            .put("sheep_jeb", "https://textures.minecraft.net/texture/233326765a190ebf90d5486d71f20e2597e4bee2a391fecbbd80debfe1f82d78")
            .put("sheep_light_blue", "https://textures.minecraft.net/texture/ebf23af8719c437b3ee84019ba3c9e69ca854d3a8afd5cba6d9696c053b48614")
            .put("sheep_light_gray", "https://textures.minecraft.net/texture/1d2e2e93a142bfd43f240d37de8f9b0976e76e65b22651908259e46db770e")
            .put("sheep_lime", "https://textures.minecraft.net/texture/6bead0342ae89b8dfd3d711a60add65e2c2bfea8d0bd274a7587deed7a31892e")
            .put("sheep_magenta", "https://textures.minecraft.net/texture/a8e1f05f0dacca63a731874f90a693ffe21ff832e2b1e1d07b65c8764526f089")
            .put("sheep_orange", "https://textures.minecraft.net/texture/f684d04fa80aa59da14535dead3883d097fbba400625659f5259964806ba66f0")
            .put("sheep_pink", "https://textures.minecraft.net/texture/6363e8a93d287a84e640309ae83ca1de0a0b257505a20ec55b3349d40a44854")
            .put("sheep_purple", "https://textures.minecraft.net/texture/3449d08291dae45a24673619602f435b57f4cd4e9e98d2e0fbec4f18144781d3")
            .put("sheep_red", "https://textures.minecraft.net/texture/5478e057158de6f45e2541cd17788e640ccb59723de59c254e82ab5711f3fc27")
            .put("sheep_white", "https://textures.minecraft.net/texture/6dfe7cc46d749b153261c1dc11abbf2a3108ea1ba0b2650280eed1592dcfc75b")
            .put("sheep_yellow", "https://textures.minecraft.net/texture/94b28f035735906f82ffc4dba99c9f0b55240e426cd1c525a9aa77180eec4934")
            .build()
            .entrySet()
            .stream()
            .map(entry -> new AbstractMap.SimpleImmutableEntry<>(entry.getKey(), "{\"textures\":{\"SKIN\":{\"url\":\"" + entry.getValue() + "\"}}}"))
            .map(entry -> new AbstractMap.SimpleImmutableEntry<>(entry.getKey(), Base64.getEncoder().encodeToString(entry.getValue().getBytes())))
            .collect(ImmutableMap.toImmutableMap(Map.Entry::getKey, Map.Entry::getValue));
}