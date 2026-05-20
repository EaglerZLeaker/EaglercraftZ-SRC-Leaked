package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelBee extends ModelBase {
    public ModelRenderer body;
    public ModelRenderer wings;
    public ModelRenderer stinger;
    public ModelRenderer antenna;
    
    public ModelBee() {
        this.textureWidth = 64;
        this.textureHeight = 64;
        
        this.body = new ModelRenderer(this, 0, 0);
        this.body.addBox(-2.5F, -2.5F, -4.0F, 5, 5, 8);
        this.body.setRotationPoint(0.0F, 19.0F, 0.0F);
        
        this.wings = new ModelRenderer(this, 0, 13);
        this.wings.addBox(-4.5F, 0.0F, -2.5F, 9, 0, 5);
        this.wings.setRotationPoint(0.0F, 19.0F, 0.0F);
        
        this.stinger = new ModelRenderer(this, 26, 0);
        this.stinger.addBox(0.0F, 0.0F, 4.0F, 0, 1, 2);
        this.stinger.setRotationPoint(0.0F, 19.0F, 0.0F);
        
        this.antenna = new ModelRenderer(this, 0, 18);
        this.antenna.addBox(-4.5F, -5.0F, -2.0F, 9, 5, 0);
        this.antenna.setRotationPoint(0.0F, 19.0F, 0.0F);
    }
    
    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.body.render(scale);
        this.wings.render(scale);
        this.stinger.render(scale);
        this.antenna.render(scale);
    }
    
    @Override
    public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale, Entity entity) {
        // Wing flapping animation
        this.wings.rotateAngleZ = MathHelper.cos(ageInTicks * 3.0F) * (float)Math.PI * 0.15F;
        
        // Body bobbing
        this.body.rotationPointY = 19.0F + MathHelper.cos(ageInTicks * 0.5F) * 0.3F;
    }
}