package net.minecraft.item;

import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.stats.StatList;
import net.minecraft.util.StatCollector;
import java.util.List;

public class ItemTrident extends Item {
    public ItemTrident() {
        this.setUnlocalizedName("trident");
        this.setCreativeTab(CreativeTabs.tabCombat);
        this.setMaxStackSize(1);
    }

    @Override
    public void addInformation(ItemStack stack, EntityPlayer player, List list, boolean advanced) {
        list.add(StatCollector.translateToLocal("§a1.1 Attack Speed"));
    }

    @Override
    public ItemStack onItemRightClick(ItemStack itemStack, World world, EntityPlayer player) {
        if (!world.isRemote) {
            // Spawn the trident entity
            //world.spawnEntityInWorld(new EntityTrident(world, entityplayer));
        }
        return itemStack;
    }
}