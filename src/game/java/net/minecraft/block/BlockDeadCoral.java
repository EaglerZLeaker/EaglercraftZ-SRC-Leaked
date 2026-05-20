package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import java.util.Random;
import java.util.List;

public class BlockDeadCoral extends BlockCoral {
    public BlockDeadCoral() {
//        super(name);
    }
    
    @Override
    protected void die(World world, int x, int y, int z) {
        // Dead coral doesn't die further
    }
}