package net.minecraft.item;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.model.ModelShield;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;

public class ItemShield extends Item {
    public ItemShield() {
        this.setMaxStackSize(1);
        this.setMaxDamage(336);
        //this.setMaxDamage(material.getMaxUses());
        //this.setUnlocalizedName("shield");
        //this.setTextureName("shield");
        this.setCreativeTab(CreativeTabs.tabCombat);
    }

    //@Override
    public EnumAction getItemUseAction(ItemStack var1) {
		return EnumAction.BLOCK;
	}

    //@Override
    public int getMaxItemUseDuration(ItemStack var1) {
        return 72000;
    }

    //public boolean onItemRightClick(ItemStack itemstack, EntityLivingBase var2, EntityLivingBase entitylivingbase) {
    //public boolean onItemRightClick(ItemStack itemStackIn, World worldIn, EntityPlayer playerIn) {
		//itemStackIn.damageItem(1, playerIn);
		//return true;
	//}

//    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn)
    //{
        //ItemStack itemstack = playerIn.getHeldItem(handIn);
        // playerIn.setActiveHand(handIn);
        // return new ActionResult<ItemStack>(EnumActionResult.SUCCESS, itemstack);
    //}

    //@Override
    public ItemStack onItemRightClick(ItemStack itemStackIn, World worldIn, EntityPlayer playerIn) {
        playerIn.setItemInUse(itemStackIn, this.getMaxItemUseDuration(itemStackIn));
        itemStackIn.damageItem(1, playerIn);
		//return true;
        return itemStackIn;
    }

    //@Override
    //public boolean onItemUse(ItemStack stack, EntityPlayer playerIn, World worldIn, BlockPos pos, EnumFacing side, float hitX, float hitY, float hitZ) {
        //return true;
    //}

    //@Override
    public boolean hitEntity(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
        return false;
    }

    //@Override
    public boolean isFull3D() {
        return true;
    }

    public boolean isDamageable() {
        return true;
    }
    
    //@Override
    public int getItemEnchantability() {
        return 15;
    }
}