package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.world.IBlockAccess;
//import net.minecraft.util.IIcon;

public class BlockCoralFan extends Block {
    public BlockCoralFan() {
        super(Material.plants);
//        this.setBlockName(name)
//            .setHardness(0.5F)
//            .setResistance(0.5F)
//            .setStepSound(soundTypeGrass)
            this.setCreativeTab(CreativeTabs.tabDecorations);
    }
    
    @Override
    public boolean isOpaqueCube() {
        return false;
    }
    
//    @Override
    public boolean renderAsNormalBlock() {
        return false;
    }
    
    @Override
    public int getRenderType() {
        return 1; // Crossed squares render
    }
    
//    @Override
    public boolean shouldSideBeRendered(IBlockAccess world, int x, int y, int z, int side) {
        return true;
    }
}