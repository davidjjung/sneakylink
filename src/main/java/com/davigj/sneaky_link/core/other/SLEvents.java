package com.davigj.sneaky_link.core.other;

import com.davigj.sneaky_link.core.SLConfig;
import com.davigj.sneaky_link.core.SneakyLink;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = SneakyLink.MOD_ID)
public class SLEvents {
    @SubscribeEvent
    public static void onSneakyLink (PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        double radius = SLConfig.COMMON.collectionRadius.get();
        double depth = SLConfig.COMMON.collectionDepth.get();
        double height = SLConfig.COMMON.collectionHeight.get();

        if (SLConfig.COMMON.scalesWithAttribute.get()) {
            double reach = player.getAttributeValue(Attributes.BLOCK_INTERACTION_RANGE);
            double scale = (reach / Player.DEFAULT_BLOCK_INTERACTION_RANGE) * SLConfig.COMMON.attributeBonusMultiplier.get();
            radius *= scale;
            depth *= scale;
            height *= scale;
        }

        if (player.isCrouching() && !player.level().isClientSide && player.tickCount % 4 == 0) {
            AABB boundingBox = new AABB(player.getX() - radius, player.getY() - depth,
                    player.getZ() - radius,player.getX() + radius, player.getY() + height, player.getZ() + radius);
            for (ItemEntity itemEntity : player.level().getEntitiesOfClass(ItemEntity.class, boundingBox)) {
                if (SLConfig.COMMON.instantPickup.get()) {
                    itemEntity.setNoPickUpDelay();
                }
                itemEntity.playerTouch(player);
            }
        }
    }
}