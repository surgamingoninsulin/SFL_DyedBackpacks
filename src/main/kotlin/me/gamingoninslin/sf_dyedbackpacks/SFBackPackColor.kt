package me.gamingoninslin.sf_dyedbackpacks

import org.bukkit.Material

/**
 * The dye/wool colors a [SFDyedBackPack] can be crafted in, each paired with the
 * wool [Material] used in its recipe and the head texture shown in its icon.
 *
 * Display names use legacy '&' color codes (translated by Slimefun's item stack
 * helpers) instead of the deprecated [org.bukkit.ChatColor] enum.
 *
 * Ported from Slimefun-Addon-Community/DyedBackpacks (MIT License, (c) TheBusyBiscuit).
 */
enum class SFBackPackColor(val displayName: String, val woolMaterial: Material, val texture: String) {
    WHITE("&fWhite", Material.WHITE_WOOL, "ebdf8d53bdb932c223c627bbb8c1e0c5e351a616cd8056929c66e6dce44433db"),
    ORANGE("&6Orange", Material.ORANGE_WOOL, "a37a35522f67b2af92345592846b702b9afb9d7c8dbad5ea150673c9e44de3"),
    MAGENTA("&dMagenta", Material.MAGENTA_WOOL, "36575fcccadae87c0842f53de5e0ffa75851696866d81e1b72828348db5256"),
    LIGHT_BLUE("&bLight Blue", Material.LIGHT_BLUE_WOOL, "a3c153c391c34e2d328a60839e683a9f82ad3048299d8bc6a39e6f915cc5a"),
    YELLOW("&eYellow", Material.YELLOW_WOOL, "a254aacbf623175ff98df7ae366e0b89e91713441752f3cdf965f038b174b5"),
    LIME("&aLime", Material.LIME_WOOL, "a9909a9779b946b9787442fa483af4de4b2f19fd40dc2370f7a9b8f521f21ddc"),
    PINK("&dPink", Material.PINK_WOOL, "bddafdcb1a8df426229d7879b1e4a336fc9ab3bdc146bb4ed3be4bbf7b5b835"),
    DARK_GRAY("&8Dark Gray", Material.GRAY_WOOL, "6536ad978e1ce5050f43b7a6b3859eb49406b4f1043802a711cdc80c090c35d"),
    LIGHT_GRAY("&7Light Gray", Material.LIGHT_GRAY_WOOL, "5a5fc7635296ca183fd30b0fb5f4c18cfc216768f0fbebb865e0211ab43b7b"),
    CYAN("&3Cyan", Material.CYAN_WOOL, "df70fab3246fe027ce0bba885a73c6e82d8ff8f358231e8461f956560cfa58f"),
    PURPLE("&5Purple", Material.PURPLE_WOOL, "5eb65bbe744945841e9234a33b5ce5cc236f6a2fc93a1a3ae42df77c9084df1e"),
    BLUE("&1Blue", Material.BLUE_WOOL, "8224b2c7391eb5bfcb278431d5c827cb26349526c7bc535b1e95f6df9f3fdf3"),
    BROWN("&6Brown", Material.BROWN_WOOL, "efb6a3d7dba97bb6e7f79a15627aec6369791233f833fa749ef21bed79e59e98"),
    GREEN("&2Green", Material.GREEN_WOOL, "28a127f1cfd79986e7bd95d92de4f4f68040e4f899f81b1f8f3ca15b64f50f3"),
    RED("&4Red", Material.RED_WOOL, "85e4f9da68c81fa481eecdca48a138cecde2cddffeeae84ab1afd24a363e028"),
    BLACK("&8Black", Material.BLACK_WOOL, "a9ab1fdcbe878d1e55bdd43cebc5e43836a6da69541f4a233fe88f1305668"),
}
