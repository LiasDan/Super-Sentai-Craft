package com.liasdan.supersentaicraft.util;

import com.liasdan.supersentaicraft.items.others.RangerChangerItem;
import com.liasdan.supersentaicraft.network.payload.AnimPayload;
import com.liasdan.supersentaicraft.network.payload.EndAnimationPayload;
import com.liasdan.supersentaicraft.network.payload.StartPosePayload;
import com.zigythebird.playeranim.animation.PlayerAnimResources;
import com.zigythebird.playeranimcore.animation.Animation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

import static com.liasdan.supersentaicraft.SuperSentaiCraftCore.MODID;
import static com.liasdan.supersentaicraft.attachments.AttachmentTypes.*;

public class AnimationUtil {
    public static boolean canPose(LivingEntity poser) {
        return !poser.getItemBySlot(EquipmentSlot.FEET).toString().contains("kamenridercraft") && !poser.isVisuallyCrawling()
                && !poser.isSleeping() && !poser.isSwimming() && !poser.isPassenger() && !poser.walkAnimation.isMoving()
                && (poser.onGround() || poser instanceof Player player && player.isCreative())
                && !poser.isCrouching() && !poser.onClimbable() && poser.getData(POSE_COOLDOWN) <= 0 &&
                poser.getData(USED_ABILITY).isEmpty();
    }

    public static void playPose(LivingEntity poser, String poseName) {
        if (poser instanceof Player && poser.level() instanceof ServerLevel) {
            PacketDistributor.sendToAllPlayers(new StartPosePayload(poseName.toLowerCase(), poser.getStringUUID()));
            poser.setData(IS_POSING, true);
        }
    }

    public static void forcePlayPose(LivingEntity poser, String poseName) {
        if (poser instanceof Player && poser.level() instanceof ServerLevel) {
            PacketDistributor.sendToAllPlayers(new AnimPayload(poseName.toLowerCase(),"pose", true, poser.getStringUUID()));
            poser.setData(IS_POSING, true);
        }
    }

    public static void stopPosing(LivingEntity poser) {
        if (poser instanceof Player && poser.level() instanceof ServerLevel) {
            poser.setData(IS_POSING, false);
            poser.setData(POSE_COOLDOWN, 20);
            PacketDistributor.sendToAllPlayers(new EndAnimationPayload(poser.getStringUUID(), "pose", false));
        }
    }

    public static void forceStopPosing(LivingEntity poser) {
        if (poser instanceof Player && poser.level() instanceof ServerLevel) {
            poser.setData(IS_POSING, false);
            poser.setData(POSE_COOLDOWN, 20);
            PacketDistributor.sendToAllPlayers(new EndAnimationPayload(poser.getStringUUID(), "pose", true));
        }
    }

    public static @Nullable Animation getAnim(String poseName) {
        return PlayerAnimResources.getAnimation(ResourceLocation.fromNamespaceAndPath(MODID, poseName.toLowerCase()));
    }

    public static String getAnimRiderName(RangerChangerItem driverItem) {
        String riderName = driverItem.riderName.toLowerCase();
        return switch (riderName) {
            default -> riderName;
        };
    }
}
