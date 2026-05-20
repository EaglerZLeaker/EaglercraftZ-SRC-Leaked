package net.minecraft.client.particle;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.world.World;
//import org.lwjgl.opengl.GL11;

public class EntityTotemFX extends EntityFX {
    private float totemParticleScale;
    
    public EntityTotemFX(World world, double x, double y, double z, double motionX, double motionY, double motionZ) {
        super(world, x, y, z, motionX, motionY, motionZ);
        this.motionX = motionX;
        this.motionY = motionY;
        this.motionZ = motionZ;
        
        // Totem particles are yellow/green
        this.particleRed = 0.6F + this.rand.nextFloat() * 0.4F;
        this.particleGreen = 0.8F + this.rand.nextFloat() * 0.2F;
        this.particleBlue = 0.2F + this.rand.nextFloat() * 0.2F;
        
        this.particleScale = 1.0F + this.rand.nextFloat() * 0.5F;
        this.totemParticleScale = this.particleScale;
        this.particleMaxAge = 20 + this.rand.nextInt(10);
        
        this.noClip = true;
    }
    
//    @Override
    public void renderParticle(Tessellator tessellator, float partialTicks, float rotationX, float rotationZ, float rotationYZ, float rotationXY, float rotationXZ) {
        float ageScale = ((float)this.particleAge + partialTicks) / (float)this.particleMaxAge;
        this.particleScale = this.totemParticleScale * (1.0F - ageScale * ageScale * 0.5F);
        
//        super.renderParticle(tessellator, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
    }
    
    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        
        if (this.particleAge++ >= this.particleMaxAge) {
            this.setDead();
        }
        
        // Move upward and slightly outward
        this.motionY += 0.01D;
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        
        // Fade out
        this.particleAlpha = 1.0F - ((float)this.particleAge / (float)this.particleMaxAge);
        
        // Slow down
        this.motionX *= 0.95D;
        this.motionY *= 0.95D;
        this.motionZ *= 0.95D;
    }
    
    @Override
    public int getFXLayer() {
        return 2; // Use the particle texture atlas
    }
}