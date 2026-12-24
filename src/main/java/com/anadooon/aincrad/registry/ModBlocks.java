package com.anadooon.aincrad.registry;

import com.anadooon.aincrad.AincradMod;
import com.anadooon.aincrad.block.ForgeAnvilBlock;
import com.anadooon.aincrad.block.TeleportGateBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AincradMod.MOD_ID);

    public static final DeferredBlock<Block> CITY_STONE = BLOCKS.registerSimpleBlock(
            "city_stone",
            props -> BlockBehaviour.Properties.of().strength(3.0f, 6.0f).sound(SoundType.STONE)
    );

    public static final DeferredBlock<Block> DUNGEON_WALL = BLOCKS.registerSimpleBlock(
            "dungeon_wall",
            props -> BlockBehaviour.Properties.of().strength(4.0f, 8.0f).sound(SoundType.DEEPSLATE)
    );

    public static final DeferredBlock<Block> BOSS_DOOR = BLOCKS.registerSimpleBlock(
            "boss_door",
            props -> BlockBehaviour.Properties.of().strength(-1.0f, 3600000.0f).sound(SoundType.METAL)
    );

    public static final DeferredBlock<TeleportGateBlock> TELEPORT_GATE = BLOCKS.registerBlock(
            "teleport_gate",
            TeleportGateBlock::new,
            props -> BlockBehaviour.Properties.of().strength(5.0f, 10.0f).lightLevel(s -> 10).sound(SoundType.AMETHYST)
    );

    public static final DeferredBlock<ForgeAnvilBlock> FORGE_ANVIL = BLOCKS.registerBlock(
            "forge_anvil",
            ForgeAnvilBlock::new,
            props -> BlockBehaviour.Properties.of().strength(5.0f, 12.0f).sound(SoundType.ANVIL)
    );

    // Floor 1 Flora
    public static final DeferredBlock<Block> WILD_WHEAT = BLOCKS.registerSimpleBlock(
            "wild_wheat",
            props -> BlockBehaviour.Properties.of().noCollision().instabreak().sound(SoundType.GRASS)
    );

    public static final DeferredBlock<Block> AZURE_BLOSSOM = BLOCKS.registerSimpleBlock(
            "azure_blossom",
            props -> BlockBehaviour.Properties.of().noCollision().instabreak().sound(SoundType.GRASS)
    );

    public static final DeferredBlock<Block> WHITE_STARFLOWER = BLOCKS.registerSimpleBlock(
            "white_starflower",
            props -> BlockBehaviour.Properties.of().noCollision().instabreak().sound(SoundType.GRASS)
    );

    public static final DeferredBlock<Block> BERRY_BUSH = BLOCKS.registerSimpleBlock(
            "berry_bush",
            props -> BlockBehaviour.Properties.of().noCollision().instabreak().sound(SoundType.SWEET_BERRY_BUSH)
    );

    private ModBlocks() {
    }
}
