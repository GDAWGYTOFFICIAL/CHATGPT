package com.gdawg.theendupdate;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class TheEndUpdate implements ModInitializer {
    public static final String MOD_ID = "the_end_update";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static ServerLevel pendingAwakening;

    @Override
    public void onInitialize() {
        LOGGER.info("The End Update is awakening...");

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
            LOGGER.info("The Outer End has awakened! (Alpha: gateway is not linked to the custom dimension yet.)");
        });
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

            // Four stepped iron-block layers form a valid beacon base.
            for (int layer = 0; layer < 4; layer++) {
                int radius = 4 - layer;
                for (int dx = -radius; dx <= radius; dx++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        level.setBlockAndUpdate(
                                beaconPos.offset(dx, -4 + layer, dz),
                                Blocks.IRON_BLOCK.defaultBlockState()
                        );
                    }
                }
            }

            level.setBlockAndUpdate(beaconPos, Blocks.BEACON.defaultBlockState());
            // Stained glass colors the beacon beam without blocking it.
            level.setBlockAndUpdate(beaconPos.above(), Blocks.STAINED_GLASS.purple().defaultBlockState());
            level.setBlockAndUpdate(beaconPos.above(2), Blocks.AIR.defaultBlockState());
        }
    }

    private static void createFloatingGatewayFrame(ServerLevel level) {
        // In the standard End layout, this is 100 blocks above the exit fountain.
        // The End Gateway is intentionally still vanilla in this alpha.
        BlockPos center = new BlockPos(0, 164, 0);
        level.setBlockAndUpdate(center, Blocks.END_GATEWAY.defaultBlockState());

        for (int dx = -3; dx <= 3; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                int edge = Math.max(Math.abs(dx), Math.abs(dz));
                if (edge == 3 && (dx != 0 || dz != 0)) {
                    level.setBlockAndUpdate(
                            center.offset(dx, 0, dz),
                            Blocks.STAINED_GLASS.purple().defaultBlockState()
                    );
                }
            }
        }

        for (int y = 1; y <= 5; y++) {
            level.setBlockAndUpdate(center.above(y), Blocks.AIR.defaultBlockState());
        }
    }
}
