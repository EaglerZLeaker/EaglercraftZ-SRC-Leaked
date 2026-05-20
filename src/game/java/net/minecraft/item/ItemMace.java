package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ItemMace extends ItemSword {
    
    public ItemMace(ToolMaterial material) {
        super(material);
        this.setMaxDamage(material.getMaxUses());
        this.setCreativeTab(CreativeTabs.tabCombat);
        this.setFull3D();
    }
    
    @Override
    public boolean hitEntity(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
        boolean hitResult = super.hitEntity(stack, target, attacker);
        
        // Apply mace's special effects
        stack.damageItem(1, attacker);
        
        // Strong upward knockback
        target.addVelocity(0.0D, 0.5D, 0.0D);
        
        // Check for Wind Burst enchantment
        int windBurstLevel = EnchantmentHelper.getEnchantmentLevel(Enchantment.windBurst.effectId, stack);
        
        // Apply mace damage
        float baseDamage = 7.0F; // Slightly less than diamond sword
        
        // Bonus damage from falling (like in 1.21)
        if (attacker instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) attacker;
            float bonusDamage = 0.0F;
            
            if (player.fallDistance > 0.0F && !player.onGround && !player.isOnLadder() && !player.isInWater()) {
                // Calculate smash damage based on fall distance
                bonusDamage = player.fallDistance * 2.0F;
                
                // AOE effect for falling smash
                if (!player.worldObj.isRemote) {
                    double radius = 3.0D + (windBurstLevel * 0.5D); // Wind Burst increases radius
                    java.util.List<EntityLivingBase> entities = player.worldObj.getEntitiesWithinAABB(
                        EntityLivingBase.class,
                        target.getEntityBoundingBox().expand(radius, radius, radius)
                    );
                    
                    for (EntityLivingBase entity : entities) {
                        if (entity != player && entity != target && entity.getDistanceToEntity(player) <= radius) {
                            // Secondary targets take reduced damage
                            entity.attackEntityFrom(net.minecraft.util.DamageSource.causePlayerDamage(player), 2.0F + windBurstLevel);
                            
                            // Apply knockback
                            Vec3 dir = entity.getPositionVector().subtract(player.getPositionVector()).normalize();
                            entity.addVelocity(dir.xCoord * 1.5D, 0.5D, dir.zCoord * 1.5D);
                        }
                    }
                    
                    // Note: We DON'T reset fallDistance here - Wind Burst will do it if it triggers
                    // This allows the enchantment to use the fall distance for launch power
                }
                
                // Extra durability damage for powerful hits
                stack.damageItem(2, player);
            }
            
            // Apply damage to main target
            target.attackEntityFrom(net.minecraft.util.DamageSource.causePlayerDamage(player), baseDamage + bonusDamage);
            
            // Wind Burst enchantment will automatically trigger via onEntityDamaged
            // But we need to make sure the fall distance is preserved for it
        } else {
            target.attackEntityFrom(net.minecraft.util.DamageSource.causeMobDamage(attacker), baseDamage);
        }
        
        return hitResult;
    }
    
    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        // No right-click functionality for mace
        return stack;
    }
    
    @Override
    public int getItemEnchantability() {
        return 15; // Same as diamond tools
    }
    
    //@Override
    //public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        // Allow Wind Burst and standard weapon enchantments
//        return super.canApplyAtEnchantingTable(stack, enchantment) || 
               //enchantment == Enchantment.windBurst;
    //}
}