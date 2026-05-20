package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import java.util.Random;
import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IStringSerializable;
import net.minecraft.world.IBlockAccess;

public class BlockCoral extends Block {
    public BlockCoral() {
        super(Material.rock);
//        this.setBlockName(name)
//            .setHardness(1.5F)
//            .setResistance(6.0F)
//            .setStepSound(soundTypeStone)
            this.setCreativeTab(CreativeTabs.tabDecorations);
    }

//    @Override
    public void onNeighborBlockChange(World world, int x, int y, int z, Block neighbor) {
        if (!this.isInWater(world, x, y, z)) {
            this.die(world, x, y, z);
        }
    }

//    @Override
    public void onBlockAdded(World world, int x, int y, int z) {
        if (!this.isInWater(world, x, y, z)) {
            this.die(world, x, y, z);
        }
    }

    private boolean isInWater(World world, int x, int y, int z) {
        //for (EnumFacing facing : EnumFacing.values()) {
//            if (world.getBlock(x + facing.getFrontOffsetX(), 
//                               (y + facing.getFrontOffsetY), 
//                               z + facing.getFrontOffsetZ()).getMaterial() == Material.water) {
                return true;
//            }
//        }
//        return false;
    }

    protected void die(World world, int x, int y, int z) {
        // Override in specific coral classes
    }}
//}