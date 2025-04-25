package com.davigj.sneaky_link.core.other;

import com.davigj.sneaky_link.core.SLConfig;
import com.davigj.sneaky_link.core.SneakyLink;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SneakyLink.MOD_ID)
public class SLEvents {
    @SubscribeEvent
    public static void onSneakyLink (TickEvent.PlayerTickEvent event) {
        Player player = event.player;
        double radius = SLConfig.COMMON.collectionRadius.get();
        double depth = SLConfig.COMMON.collectionDepth.get();
        double height = SLConfig.COMMON.collectionHeight.get();
        if (player.isCrouching() && !player.level().isClientSide && player.tickCount % 4 == 0 && event.phase == TickEvent.Phase.END) {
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