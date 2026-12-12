package me.gamingoninslin.sf_dyedbackpacks

import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon
import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.researches.Research
import io.github.thebusybiscuit.slimefun4.implementation.SlimefunItems
import io.github.thebusybiscuit.slimefun4.libraries.dough.config.Config
import io.github.thebusybiscuit.slimefun4.libraries.dough.items.CustomItemStack
import io.github.thebusybiscuit.slimefun4.libraries.dough.skins.PlayerHead
import io.github.thebusybiscuit.slimefun4.libraries.dough.skins.PlayerSkin
import org.bstats.bukkit.Metrics
import org.bukkit.NamespacedKey
import org.bukkit.plugin.java.JavaPlugin

/**
 * Adds a dyed variant of every vanilla Slimefun backpack (small through radiant), one
 * per wool color. Each backpack keeps its parent's storage size and is crafted from
 * eight wool blocks of that color, four leather, and the base backpack.
 *
 * Ported from Slimefun-Addon-Community/DyedBackpacks (MIT License, (c) TheBusyBiscuit)
 * to run against wickidcow/Slimefun-Legacy.
 */
class DyedBackPacksMain : JavaPlugin() {

    // SlimefunAddon's default getName()/getLogger() collide with JavaPlugin's own
    // final implementations; Kotlin refuses to compile that overlap if this class
    // implements SlimefunAddon directly, so the addon identity lives on a delegate.
    val addon: SlimefunAddon = object : SlimefunAddon {
        override fun getJavaPlugin(): JavaPlugin = this@DyedBackPacksMain

        override fun getBugTrackerURL(): String = "https://github.com/GamingOnInsulin/SF_DyedBackPacks/issues"
    }

    override fun onEnable() {
        Metrics(this, 5778)

        val config = Config(this)
        val research = Research(NamespacedKey(this, "dyed_backpacks"), 17200, "Dyed Backpacks", 24)
        val itemGroup = ItemGroup(
            NamespacedKey(this, "dyed_backpacks"),
            CustomItemStack(PlayerHead.getItemStack(PlayerSkin.fromHashCode(SFBackPackColor.RED.texture)), "&4Dyed Backpacks"),
            2,
        )

        if (config.getBoolean("backpacks.small")) createBackpacks(itemGroup, research, SlimefunItems.BACKPACK_SMALL, 9)
        if (config.getBoolean("backpacks.normal")) createBackpacks(itemGroup, research, SlimefunItems.BACKPACK_MEDIUM, 18)
        if (config.getBoolean("backpacks.large")) createBackpacks(itemGroup, research, SlimefunItems.BACKPACK_LARGE, 27)
        if (config.getBoolean("backpacks.woven")) createBackpacks(itemGroup, research, SlimefunItems.WOVEN_BACKPACK, 36)
        if (config.getBoolean("backpacks.gilded")) createBackpacks(itemGroup, research, SlimefunItems.GILDED_BACKPACK, 45)
        if (config.getBoolean("backpacks.radiant")) createBackpacks(itemGroup, research, SlimefunItems.RADIANT_BACKPACK, 54)

        research.register()
    }

    private fun createBackpacks(itemGroup: ItemGroup, research: Research, backpack: SlimefunItemStack, size: Int) {
        val meta = backpack.itemMeta
        val lore = meta.lore?.toTypedArray() ?: emptyArray()

        for (color in SFBackPackColor.entries) {
            val item = SlimefunItemStack(
                "DYED_${backpack.itemId}_${color.name}",
                color.texture,
                "${meta.displayName} &7(${color.displayName}&7)",
                *lore,
            )
            val dyed = SFDyedBackPack(size, itemGroup, item, backpack, color)
            research.addItems(dyed)
            dyed.register(addon)
        }
    }
}
