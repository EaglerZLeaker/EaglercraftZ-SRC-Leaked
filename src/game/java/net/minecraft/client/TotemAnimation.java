package net.minecraft.client;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.client.particle.EntityTotemFX;

public class TotemAnimation {
    
    public static void playTotemAnimation(EntityPlayer player) {
        if (player.worldObj.isRemote) { // Client side only
            spawnTotemParticles(player);
            playTotemSound(player);
            addTotemGlow(player);
        }
    }
    
    private static void spawnTotemParticles(EntityPlayer player) {
        World world = player.worldObj;
        
        // Spawn particles in a circle around the player
        for (int i = 0; i < 360; i += 10) {
            double angle = Math.toRadians(i);
            double radius = 1.0D;
            
            double x = player.posX + Math.cos(angle) * radius;
            double y = player.posY + player.getEyeHeight();
            double z = player.posZ + Math.sin(angle) * radius;
            
            // Calculate motion (outward from center)
            double motionX = Math.cos(angle) * 0.1D;
            double motionY = 0.1D + world.rand.nextDouble() * 0.1D;
            double motionZ = Math.sin(angle) * 0.1D;
            
            // Create totem particle
            EntityFX particle = new EntityTotemFX(world, x, y, z, motionX, motionY, motionZ);
            Minecraft.getMinecraft().effectRenderer.addEffect(particle);
        }
        
        // Additional upward spiral particles
        for (int i = 0; i < 50; i++) {
            double offsetX = (world.rand.nextDouble() - 0.5D) * 2.0D;
            double offsetY = world.rand.nextDouble() * 2.0D;
            double offsetZ = (world.rand.nextDouble() - 0.5D) * 2.0D;
            
            double x = player.posX + offsetX;
            double y = player.posY + offsetY;
            double z = player.posZ + offsetZ;
            
            double motionX = (world.rand.nextDouble() - 0.5D) * 0.02D;
            double motionY = 0.1D + world.rand.nextDouble() * 0.1D;
            double motionZ = (world.rand.nextDouble() - 0.5D) * 0.02D;
            
            EntityFX particle = new EntityTotemFX(world, x, y, z, motionX, motionY, motionZ);
            Minecraft.getMinecraft().effectRenderer.addEffect(particle);
        }
    }
    
    private static void playTotemSound(EntityPlayer player) {
        // Sound is already played in the activation method
        // This is for additional sound effects if needed
        player.worldObj.playSound(player.posX, player.posY, player.posZ, 
            "random.totem", 1.0F, 1.0F, false);
    }
    
    private static void addTotemGlow(EntityPlayer player) {
        // Set the player to glow for a few seconds
        player.addPotionEffect(new net.minecraft.potion.PotionEffect(
            net.minecraft.potion.Potion.nightVision.id, 200, 0));
        
        // Also add a glowing outline effect
//        player.setGlowing(true);
        
        // Schedule to remove glow after effect
        new java.util.Timer().schedule(
            new java.util.TimerTask() {
                @Override
                public void run() {
//                    player.setGlowing(false);
                }
            }, 
            2000 // 2 seconds
        );
    }
}