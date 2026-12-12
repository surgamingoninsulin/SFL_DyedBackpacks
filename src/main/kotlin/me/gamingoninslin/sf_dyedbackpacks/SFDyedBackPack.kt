package me.gamingoninslin.sf_dyedbackpacks

import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType
import io.github.thebusybiscuit.slimefun4.implementation.items.backpacks.SlimefunBackpack
import org.bukkit.Material
import org.bukkit.inventory.ItemStack

/**
 * A colored variant of a vanilla Slimefun backpack, crafted from eight wool blocks
 * (of [color]), four leather, and the base backpack in the enhanced crafting table.
 *
 * Ported from Slimefun-Addon-Community/DyedBackpacks (MIT License, (c) TheBusyBiscuit).
 */
class SFDyedBackPack(
    size: Int,
    itemGroup: ItemGroup,
    item: SlimefunItemStack,
    backpack: SlimefunItemStack,
    val color: SFBackPackColor,
) : SlimefunBackpack(size, itemGroup, item, RecipeType.ENHANCED_CRAFTING_TABLE, createRecipe(backpack, color)) {

    companion object {
        private fun createRecipe(backpack: SlimefunItemStack, color: SFBackPackColor): Array<ItemStack> {
            val wool = ItemStack(color.woolMaterial)
            val leather = ItemStack(Material.LEATHER)

            return arrayOf(
                wool, wool, wool,
                leather, backpack, leather,
                wool, wool, wool,
            )
        }
    }
}
