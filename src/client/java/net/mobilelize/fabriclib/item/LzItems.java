package net.mobilelize.fabriclib.item;

import net.mobilelize.fabriclib.player.MainPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.jetbrains.annotations.Nullable;

/**
 * Item utilities.
 *
 * 1.21 (Yarn): net.minecraft.item.Items / ItemStack
 * 26.1 (Mojang): net.minecraft.world.item.Items / ItemStack
 *
 * Method renames:
 *   isBarrier  1.21: stack.isOf(Items.BARRIER)
 *              26.1: stack.is(Items.BARRIER)
 */
public final class LzItems {

    private LzItems() {}

    /** 1.21: stack.isOf(Items.BARRIER) */
    public static boolean isBarrier(ItemStack stack) {
        return stack.isOf(Items.BARRIER);
    }

    /**
     * Returns the local player's main hand item.
     * Returns {@code null} if no player is loaded.
     */
    @Nullable
    public static ItemStack mainHandItem() {
        return MainPlayer.mainHandItem();
    }
}
