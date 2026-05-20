package net.minecraft.block;

import net.lax1dude.eaglercraft.v1_8.EaglercraftRandom;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import java.util.Random;

public class BlockMagma extends Block {
    public BlockMagma() {
        super(Material.rock);
//        this.setBlockName("magma_block")
            this.setHardness(0.5F)
            .setResistance(30.0F)
            .setStepSound(soundTypeStone)
            .setLightLevel(0.2F) // Slight glow
            .setCreativeTab(CreativeTabs.tabBlock);
    }

    /**+
	 * Called When an Entity Collided with the Block
	 */
	public void onEntityCollidedWithBlock(World var1, BlockPos var2, IBlockState var3, Entity entity) {
		entity.attackEntityFrom(DamageSource.inFire, 1.0F);//gives fire attack
        entity.setFire(1); // Set on fire for 1 second
	}

//    @Override
    //public void onEntityCollidedWithBlock(World world, int x, int y, int z, Entity entity) {
        //if (entity instanceof EntityLivingBase && !entity.isImmuneToFire()) {
            //entity.attackEntityFrom(DamageSource.inFire, 1.0F);
            //entity.setFire(1); // Set on fire for 1 second
        //}
//        super.onEntityWalk(worldIn, pos, entityIn);
    //}

//    @Override
    public void randomDisplayTick(World world, int x, int y, int z, Random rand) {
        // Spawn bubble particles
        if (rand.nextInt(10) == 0) {
            world.spawnParticle(EnumParticleTypes.WATER_BUBBLE, 
                x + rand.nextFloat(), 
                y + 1.1F, 
                z + rand.nextFloat(), 
                0.0D, 0.0D, 0.0D);
        }

        // Spawn smoke particles occasionally
        if (rand.nextInt(20) == 0) {
            world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL,
                x + rand.nextFloat(),
                y + 1.1F,
                z + rand.nextFloat(),
                0.0D, 0.0D, 0.0D);
        }
    }

//    @Override
    //public AxisAlignedBB getCollisionBoundingBox(World world, int x, int y, int z) {
        // Slightly smaller collision box to prevent visual clipping
//        return AxisAlignedBB.getBoundingBox(x, y, z, x + 1, y + 0.875F, z + 1);
    //}
    public AxisAlignedBB getCollisionBoundingBox(World var1, BlockPos blockpos, IBlockState var3) {
		float f = 0.0625F;
		return new AxisAlignedBB((double) ((float) blockpos.getX() + f), (double) blockpos.getY(),
				(double) ((float) blockpos.getZ() + f), (double) ((float) (blockpos.getX() + 1) - f),
				(double) ((float) (blockpos.getY() + 1) - f), (double) ((float) (blockpos.getZ() + 1) - f));
	}

	public AxisAlignedBB getSelectedBoundingBox(World var1, BlockPos blockpos) {
		float f = 0.0625F;
		return new AxisAlignedBB((double) ((float) blockpos.getX() + f), (double) blockpos.getY(),
				(double) ((float) blockpos.getZ() + f), (double) ((float) (blockpos.getX() + 1) - f),
				(double) (blockpos.getY() + 1), (double) ((float) (blockpos.getZ() + 1) - f));
	}

    @Override
    public boolean isOpaqueCube() {
        return true;
    }

//    @Override
    public boolean renderAsNormalBlock() {
        return true;
    }
}