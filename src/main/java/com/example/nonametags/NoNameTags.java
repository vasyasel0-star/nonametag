package com.example.nonametags;

import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderNameTagEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(NoNameTags.MODID)
@Mod.EventBusSubscriber(modid = NoNameTags.MODID, value = Dist.CLIENT)
public class NoNameTags {
    public static final String MODID = "nonametags";

    @SubscribeEvent
    public static void onRenderNameTag(RenderNameTagEvent event) {
        if (event.getEntity() instanceof Player) {
            event.setResult(Event.Result.DENY);
        }
    }
}
