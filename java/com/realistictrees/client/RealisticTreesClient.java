package com.realistictrees.client;

import com.realistictrees.client.detector.PlacedBlockTracker;
import com.realistictrees.client.model.RealisticTreeModelPlugin;
import com.realistictrees.client.tree.TreeSkeletonManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLevelEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.event.client.player.ClientPlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RealisticTreesClient implements ClientModInitializer {
	public static final String MOD_ID = "realistictrees";
	public static final Logger LOGGER = LoggerFactory.getLogger("RealisticTrees");

	@Override
	public void onInitializeClient() {
		ModelLoadingPlugin.register(new RealisticTreeModelPlugin());

		UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> {
			if (!level.isClientSide()) {
				return InteractionResult.PASS;
			}
			ItemStack stack = player.getItemInHand(hand);
			if (stack.getItem() instanceof BlockItem blockItem) {
				BlockPos targetPos = hitResult.getBlockPos();
				if (!level.getBlockState(targetPos).is(BlockTags.REPLACEABLE)) {
					targetPos = targetPos.relative(hitResult.getDirection());
				}
				if (PlacedBlockTracker.isTrackableBlock(blockItem.getBlock())) {
					PlacedBlockTracker.markPlayerPlaced(targetPos);
					TreeSkeletonManager.invalidateNear(targetPos);
				}
			}
			return InteractionResult.PASS;
		});

		ClientPlayerBlockBreakEvents.AFTER.register((level, player, pos, state) -> {
			PlacedBlockTracker.clearPosition(pos);
			TreeSkeletonManager.invalidateNear(pos);
		});

		ClientChunkEvents.CHUNK_LOAD.register((clientLevel, chunk) -> {
			TreeSkeletonManager.onChunkLoaded(clientLevel, chunk);
		});

		ClientChunkEvents.CHUNK_UNLOAD.register((clientLevel, chunk) -> {
			TreeSkeletonManager.onChunkUnloaded(chunk.getPos());
		});

		ClientLevelEvents.AFTER_CLIENT_LEVEL_CHANGE.register((client, level) -> {
			PlacedBlockTracker.clearAll();
			TreeSkeletonManager.clearAll();
		});

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (client.level != null) {
				TreeSkeletonManager.tickPendingAnalysis(client.level);
			}
		});

		LOGGER.info("Realistic Trees (Phase 1) initialized for Minecraft 26.2 (Client-Side Visuals Only)");
	}
}
