package net.minecraft.enchantment;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraft.init.Items;

public class EnchantmentWindBurst extends Enchantment {
    
    public EnchantmentWindBurst(int id, ResourceLocation name, int weight) {
        super(id, name, weight, EnumEnchantmentType.WEAPON);
    }
    
    @Override
    public int getMinEnchantability(int level) {
        return 15 + (level - 1) * 9;
    }
    
    @Override
    public int getMaxEnchantability(int level) {
        return this.getMinEnchantability(level) + 15;
    }
    
    @Override
    public int getMaxLevel() {
        return 3; // Levels I, II, III
    }
    
    @Override
    public boolean canApply(ItemStack stack) {
        return stack.getItem() == Items.mace;
    }
    
//    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack) {
        return this.canApply(stack);
    }
    
    @Override
    public void onEntityDamaged(EntityLivingBase user, Entity target, int level) {
        if (user instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) user;
            
            // Check if player was falling
            if (player.fallDistance > 0.0F) {
                // Calculate launch height based on fall distance and enchantment level
                float fallDistance = Math.min(player.fallDistance, 30.0F); // Cap at 30 blocks
                float launchPower = calculateLaunchPower(fallDistance, level);
                
                // Launch player upward
                player.motionY = launchPower;
                
                // Add slight forward momentum based on look direction
                float yawRad = player.rotationYaw * (float)Math.PI / 180.0F;
                float pitchRad = player.rotationPitch * (float)Math.PI / 180.0F;
                
                // Forward component (reduced when looking down, increased when looking up)
                float forwardFactor = MathHelper.cos(pitchRad);
                player.motionX -= MathHelper.sin(yawRad) * forwardFactor * launchPower * 0.15F;
                player.motionZ += MathHelper.cos(yawRad) * forwardFactor * launchPower * 0.15F;
                
                // Reset fall distance to prevent fall damage
                player.fallDistance = 0.0F;
                
                // Play wind swoosh sound
                player.worldObj.playSoundAtEntity(player, "mob.endermen.portal", 0.8F, 1.5F);
                
                // Spawn wind particles
                spawnWindParticles(player.worldObj, player.posX, player.posY, player.posZ, level);
            }
        }
    }
    
    private float calculateLaunchPower(float fallDistance, int level) {
        // 1.21 Wind Burst formula approximation
        float basePower = 0.75F;
        float levelMultiplier = 1.0F + (level - 1) * 0.25F; // Level I: 1.0, II: 1.25, III: 1.5
        float fallMultiplier = Math.min(fallDistance / 3.0F, 10.0F); // Cap at 10x multiplier
        
        float launchPower = basePower * levelMultiplier * fallMultiplier;
        
        // Cap maximum launch power
        if (launchPower > 3.0F) {
            launchPower = 3.0F;
        }
        
        return launchPower;
    }
    
    private void spawnWindParticles(World world, double x, double y, double z, int level) {
        if (world.isRemote) return;
        
        // Spawn cloud particles (main wind effect)
        for (int i = 0; i < 20 + (level * 10); i++) {
            double offsetX = (world.rand.nextDouble() - 0.5D) * 2.0D;
            double offsetY = world.rand.nextDouble() * 2.0D;
            double offsetZ = (world.rand.nextDouble() - 0.5D) * 2.0D;
            
            double motionX = (world.rand.nextDouble() - 0.5D) * 0.2D;
            double motionY = 0.1D + world.rand.nextDouble() * 0.2D;
            double motionZ = (world.rand.nextDouble() - 0.5D) * 0.2D;
            
//            world.spawnParticle("cloud",
               // x + offsetX,
                //y + offsetY,
                //z + offsetZ,
                //motionX, motionY, motionZ);
        }
        
        // Add sparkle particles for magical effect
        for (int i = 0; i < 5 + (level * 5); i++) {
            //world.spawnParticle("fireworksSpark",
                //x + (world.rand.nextDouble() - 0.5D),
                //y + world.rand.nextDouble() * 2.0D,
                //z + (world.rand.nextDouble() - 0.5D),
                //0.0D, 0.05D, 0.0D);
        }
        
        // Circular wind burst effect
        for (int i = 0; i < 16; i++) {
            float angle = (float)(Math.PI * 2 * i / 16);
            float radius = 1.0F;
            
            double circleX = MathHelper.cos(angle) * radius;
            double circleZ = MathHelper.sin(angle) * radius;
            
//            world.spawnParticle("cloud",
                //x + circleX,
                //y,
                //z + circleZ,
                //circleX * 0.1D, 0.2D, circleZ * 0.1D);
        }
    }
    
    @Override
    public boolean canApplyTogether(Enchantment ench) {
        // Can be applied with most enchantments except Knockback
        return super.canApplyTogether(ench) && ench != Enchantment.knockback;
    }
    
    @Override
    public String getName() {
        return "enchantment.windBurst";
    }
}