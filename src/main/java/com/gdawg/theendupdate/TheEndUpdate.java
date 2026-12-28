package com.gdawg.theendupdate;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Set;

public final class TheEndUpdate implements ModInitializer {
    public static final String MOD_ID = "the_end_update";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static ServerLevel pendingAwakening;

    private static final BlockPos OUTBOUND_GATEWAY = new BlockPos(0, 164, 0);
    private static final BlockPos OUTER_ARRIVAL = new BlockPos(0, 91, 4);
    private static final BlockPos RETURN_GATEWAY = new BlockPos(0, 91, 0);

    @Override
    public void onInitialize() {
        LOGGER.info("The End Update 0.2.0 is awakening...");

        // The dragon is removed as KILLED once its death is complete.
        ServerEntityEvents.ENTITY_UNLOAD.register((entity, level) -> {
            if (!(entity instanceof EnderDragon)) return;
            if (entity.getRemovalReason() != Entity.RemovalReason.KILLED) return;
            if (!level.dimension().equals(Level.END)) return;
            pendingAwakening = level;
        });

        // Change blocks after entity processing has finished.
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (pendingAwakening == null) return;
            ServerLevel level = pendingAwakening;
            pendingAwakening = null;
            awakenPillars(level);
            createFloatingGatewayFrame(level);
            LOGGER.info("The Outer End has awakened! (Gateway linked.)");
        });

        // The vanilla End Gateway block does not automatically know about a custom dimension.
        // Detect players entering either custom gateway and perform the dimension transfer.
        ServerTickEvents.END_LEVEL_TICK.register(world -> {
            if (world.dimension().equals(Level.END)) {
                for (ServerPlayer player : List.copyOf(world.players())) {
                    if (nearGateway(player, OUTBOUND_GATEWAY)) {
                        ServerLevel outer = world.getServer().getLevel(
                                net.minecraft.resources.ResourceKey.create(
                                        net.minecraft.core.registries.Registries.DIMENSION,
                                        net.minecraft.resources.Identifier.fromNamespaceAndPath(MOD_ID, "outer_end")
                                )
                        );
                        if (outer != null) {
                            prepareOuterArrival(outer);
                            player.teleportTo(outer, OUTER_ARRIVAL.getX() + 0.5, OUTER_ARRIVAL.getY(),
                                    OUTER_ARRIVAL.getZ() + 0.5, Set.of(), player.getYRot(), player.getXRot(), true);
                        }
                    }
                }
            } else if (world.dimension().identifier().equals(
                    net.minecraft.resources.Identifier.fromNamespaceAndPath(MOD_ID, "outer_end"))) {
                for (ServerPlayer player : List.copyOf(world.players())) {
                    if (nearGateway(player, RETURN_GATEWAY)) {
                        ServerLevel end = world.getServer().getLevel(Level.END);
                        if (end != null) {
                            // Land beside the exit fountain, not inside its portal.
                            end.getChunk(0, 0);
                            int ground = end.getHeight(Heightmap.Types.MOTION_BLOCKING, 0, 8);
                            player.teleportTo(end, 0.5, ground, 8.5, Set.of(), player.getYRot(), player.getXRot(), true);
                        }
                    }
                }
            }
        });
    }

    private static boolean nearGateway(ServerPlayer player, BlockPos center) {
        return Math.abs(player.getX() - (center.getX() + 0.5)) <= 2.0
                && Math.abs(player.getZ() - (center.getZ() + 0.5)) <= 2.0
                && Math.abs(player.getY() - center.getY()) <= 3.0;
    }

    private static void prepareOuterArrival(ServerLevel level) {
        // A small safe landing platform and return gateway are created once when first used.
        for (int dx = -5; dx <= 5; dx++) {
            for (int dz = -5; dz <= 5; dz++) {
                level.setBlockAndUpdate(RETURN_GATEWAY.offset(dx, -1, dz), Blocks.END_STONE_BRICKS.defaultBlockState());
            }
        }
        level.setBlockAndUpdate(RETURN_GATEWAY, Blocks.END_GATEWAY.defaultBlockState());
        for (int y = 1; y <= 4; y++) {
            level.setBlockAndUpdate(RETURN_GATEWAY.above(y), Blocks.AIR.defaultBlockState());
        }
        for (int dx = -3; dx <= 3; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                if (Math.max(Math.abs(dx), Math.abs(dz)) == 3) {
                    level.setBlockAndUpdate(RETURN_GATEWAY.offset(dx, 0, dz), Blocks.STAINED_GLASS.purple().defaultBlockState());
                }
            }
        }
    }

    private static void awakenPillars(ServerLevel level) {
        // Vanilla places 10 spikes on a circle of radius 42, each topped with bedrock.
        for (int i = 0; i < 10; i++) {
            double angle = 2.0 * (-Math.PI + Math.PI / 10.0 * i);
            int x = (int) Math.floor(42.0 * Math.cos(angle));
            int z = (int) Math.floor(42.0 * Math.sin(angle));

            int top = 120;
            while (top > 70 && !level.getBlockState(new BlockPos(x, top, z)).is(Blocks.BEDROCK)) top--;
            if (top <= 70) continue;
            BlockPos beaconPos = new BlockPos(x, top + 1, z);

            for (int layer = 0; layer < 4; layer++) {
                int radius = 4 - layer;
                for (int dx = -radius; dx <= radius; dx++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        level.setBlockAndUpdate(beaconPos.offset(dx, -4 + layer, dz), Blocks.IRON_BLOCK.defaultBlockState());
                    }
                }
            }
            level.setBlockAndUpdate(beaconPos, Blocks.BEACON.defaultBlockState());
            level.setBlockAndUpdate(beaconPos.above(), Blocks.STAINED_GLASS.purple().defaultBlockState());
            level.setBlockAndUpdate(beaconPos.above(2), Blocks.AIR.defaultBlockState());
        }
    }

    private static void createFloatingGatewayFrame(ServerLevel level) {
        level.setBlockAndUpdate(OUTBOUND_GATEWAY, Blocks.END_GATEWAY.defaultBlockState());
        for (int dx = -3; dx <= 3; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                if (Math.max(Math.abs(dx), Math.abs(dz)) == 3) {
                    level.setBlockAndUpdate(OUTBOUND_GATEWAY.offset(dx, 0, dz), Blocks.STAINED_GLASS.purple().defaultBlockState());
                }
            }
        }
        for (int y = 1; y <= 5; y++) {
            level.setBlockAndUpdate(OUTBOUND_GATEWAY.above(y), Blocks.AIR.defaultBlockState());
        }
    }
}
