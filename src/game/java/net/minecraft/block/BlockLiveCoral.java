package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import java.util.Random;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockCoral;

public class BlockLiveCoral extends BlockCoral {
    //private final Block deadVariant;
    
    public BlockLiveCoral() {
//        super(name);
//        this.deadVariant = deadVariant;
    }
    
    @Override
    protected void die(World world, int x, int y, int z) {
//        world.setBlock(x, y, z, deadVariant);
    }
}