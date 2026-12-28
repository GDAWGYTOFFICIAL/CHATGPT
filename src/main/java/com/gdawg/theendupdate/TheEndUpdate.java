package com.gdawg.theendupdate;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.EndSpikeFeature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public final class TheEndUpdate implements ModInitializer {
    public static final String MOD_ID = "the_end_update";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static boolean awakenedThisSession = false;

    @Override
    public void onInitialize() {
        LOGGER.info("The End Update is awakening...");

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if (!(entity instanceof EnderDragon)) return;
            if (!(entity.level() instanceof ServerLevel level)) return;
            if (!level.dimension().equals(Level.END)) return;
            if (awakenedThisSession) return;

            awakenedThisSession = true;
            awakenPillars(level);
            createFloatingGatewayFrame(level);
            LOGGER.info("The Outer End has awakened! (Alpha: gateway is not linked to the custom dimension yet.)");
        });
    }

    private static void awakenPillars(ServerLevel level) {
        List<EndSpikeFeature.EndSpike> spikes = EndSpikeFeature.getSpikesForLevel(level);
        for (EndSpikeFeature.EndSpike spike : spikes) {
            BlockPos beaconPos = new BlockPos(spike.getCenterX(), spike.getHeight() + 1, spike.getCenterZ());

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
            level.setBlockAndUpdate(beaconPos.above(), Blocks.PURPLE_STAINED_GLASS.defaultBlockState());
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
                            Blocks.PURPLE_STAINED_GLASS.defaultBlockState()
                    );
                }
            }
        }

        for (int y = 1; y <= 5; y++) {
            level.setBlockAndUpdate(center.above(y), Blocks.AIR.defaultBlockState());
        }
    }
}
