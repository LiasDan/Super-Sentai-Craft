package com.liasdan.supersentaicraft.network;

import com.liasdan.supersentaicraft.items.others.RangerChangerItem;
import com.liasdan.supersentaicraft.items.others.RangerFormChangeItem;
import com.liasdan.supersentaicraft.network.payload.*;
import com.liasdan.supersentaicraft.world.attribute.Attributes;
import com.zigythebird.playeranim.animation.PlayerAnimResources;
import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationAccess;
import com.zigythebird.playeranimcore.animation.Animation;
import com.zigythebird.playeranimcore.animation.layered.modifier.AbstractFadeModifier;
import com.zigythebird.playeranimcore.easing.EasingType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.Objects;
import java.util.UUID;

import static com.liasdan.supersentaicraft.SuperSentaiCraftCore.MODID;
import static com.liasdan.supersentaicraft.SuperSentaiCraftCoreClient.*;
import static com.liasdan.supersentaicraft.items.others.RangerChangerItem.getFormItem;
import static com.liasdan.supersentaicraft.util.AnimationUtil.getAnim;
import static com.liasdan.supersentaicraft.util.AnimationUtil.getAnimRiderName;
import static com.zigythebird.playeranim.PlayerAnimLibMod.ANIMATION_LAYER_ID;

public class ClientPayloadHandler {

    public static void handleAttributeClientChange(final AttributeChangeClientPayload data, final IPayloadContext context) {
        if (context.player().level().getPlayerByUUID(UUID.fromString(data.id())) instanceof LivingEntity entity) {
            if (!context.player().getStringUUID().equals(data.id())) {
                switch (data.attributeName()) {
                    case "ball_rot" -> {
                        Objects.requireNonNull(entity.getAttribute(Attributes.BALL_ROT_OLD)).setBaseValue(Objects.requireNonNull(entity.getAttribute(Attributes.BALL_ROT)).getBaseValue());
                        Objects.requireNonNull(entity.getAttribute(Attributes.BALL_ROT)).setBaseValue(data.valueChange());
                    }
                    case "wheel_rot" -> {
                        Objects.requireNonNull(entity.getAttribute(Attributes.WHEEL_ROT_OLD)).setBaseValue(Objects.requireNonNull(entity.getAttribute(Attributes.WHEEL_ROT)).getBaseValue());
                        Objects.requireNonNull(entity.getAttribute(Attributes.WHEEL_ROT)).setBaseValue(data.valueChange());
                    }
                    case "cape_rot" -> {
                        Objects.requireNonNull(entity.getAttribute(Attributes.CAPE_ROT_OLD)).setBaseValue(Objects.requireNonNull(entity.getAttribute(Attributes.CAPE_ROT)).getBaseValue());
                        Objects.requireNonNull(entity.getAttribute(Attributes.CAPE_ROT)).setBaseValue(data.valueChange());
                    }
                    case "wing_out" ->
                            Objects.requireNonNull(entity.getAttribute(Attributes.WINGS_OUT)).setBaseValue(data.valueChange());
                }
            }
        }
    }

    public static void startPoseAnimations(final StartPosePayload data, final IPayloadContext context) {
        LivingEntity posingRider = context.player().level().getPlayerByUUID(UUID.fromString(data.UUID()));
        assert posingRider != null;
        Animation animation = getAnim("default.pose");
        if (data.poseName().isEmpty()) {
            if (posingRider.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RangerChangerItem driverItem) {

                RangerFormChangeItem formChangeItemOne = getFormItem(posingRider.getItemBySlot(EquipmentSlot.FEET), 1);
                String formItemName = formChangeItemOne.toString().replace("supersentaicraft:", "");
                String riderName = getAnimRiderName(driverItem);

                if (getAnim(riderName + ".pose") != null) {
                    animation = getAnim(riderName + ".pose");
                }

                if (formChangeItemOne.is(ItemTags.create(ResourceLocation.fromNamespaceAndPath(MODID, "animation/form_specific_pose")))) {
                    animation = getAnim(riderName + "." + formItemName + ".pose");
                }

            }
        } else {
            animation = PlayerAnimResources.getAnimation(ResourceLocation.fromNamespaceAndPath(MODID, data.poseName()));
        }
        try {
            assert Minecraft.getInstance().level != null;
            AbstractClientPlayer animationTarget = (AbstractClientPlayer) Minecraft.getInstance().level.getPlayerByUUID(UUID.fromString(data.UUID()));
            assert animationTarget != null;
            PlayerAnimationController controller = (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, POSE_LAYER_ID);

            assert controller != null;
            if (controller.isPlayingTriggeredAnimation()) {
                controller.removeAllModifiers();
                controller.replaceAnimationWithFade(AbstractFadeModifier.standardFadeOut(5, EasingType.EASE_IN_ELASTIC), animation);
            } else {
                controller.removeAllModifiers();
                controller.addModifierBefore(AbstractFadeModifier.standardFadeIn(10, EasingType.EASE_IN_ELASTIC));
                controller.triggerAnimation(animation);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void startAnim(final AnimPayload data, final IPayloadContext context) {
        LivingEntity posingRider = context.player().level().getPlayerByUUID(UUID.fromString(data.UUID()));
        if (posingRider != null) {
            Animation animation = PlayerAnimResources.getAnimation(ResourceLocation.fromNamespaceAndPath(MODID, data.move()));
            try {
                assert Minecraft.getInstance().level != null;
                AbstractClientPlayer animationTarget = (AbstractClientPlayer) Minecraft.getInstance().level.getPlayerByUUID(UUID.fromString(data.UUID()));
                assert animationTarget != null;
                PlayerAnimationController controller = switch (data.controller()) {
                    case "attack" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, ATTACK_LAYER_ID);
                    case "pose" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, POSE_LAYER_ID);
                    case "position_1" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, RIDER_POSITIONING_ID_1);
                    case "position_2" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, RIDER_POSITIONING_ID_2);
                    case "position_3" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, RIDER_POSITIONING_ID_3);
                    case "position_4" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, RIDER_POSITIONING_ID_4);
                    case "position_5" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, RIDER_POSITIONING_ID_5);
                    case "full_body" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, FULL_BODY_POSITIONING_ID);
                    case "flying" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, FLYING_POSITIONING_ID);
                    case "gliding" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, GLIDING_POSITIONING_ID);
                    default ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, ANIMATION_LAYER_ID);
                };
                assert controller != null;

                if (!data.forceNextPose() && Objects.requireNonNull(controller).isPlayingTriggeredAnimation()) {
                    controller.replaceAnimationWithFade(AbstractFadeModifier.standardFadeIn(10, EasingType.EASE_IN_ELASTIC), animation);
                } else {
                    controller.addModifierBefore(AbstractFadeModifier.standardFadeIn(5, EasingType.EASE_IN_ELASTIC));
                    controller.triggerAnimation(animation);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void endAnimations(final EndAnimationPayload data, final IPayloadContext context) {
        try {
            assert Minecraft.getInstance().level != null;
            AbstractClientPlayer animationTarget = (AbstractClientPlayer) Minecraft.getInstance().level.getPlayerByUUID(UUID.fromString(data.UUID()));
            if (animationTarget != null) {
                PlayerAnimationController controller = switch (data.controller()) {
                    case "attack" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, ATTACK_LAYER_ID);
                    case "pose" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, POSE_LAYER_ID);
                    case "position_1" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, RIDER_POSITIONING_ID_1);
                    case "position_2" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, RIDER_POSITIONING_ID_2);
                    case "position_3" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, RIDER_POSITIONING_ID_3);
                    case "position_4" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, RIDER_POSITIONING_ID_4);
                    case "position_5" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, RIDER_POSITIONING_ID_5);
                    case "full_body" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, FULL_BODY_POSITIONING_ID);
                    case "flying" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, FLYING_POSITIONING_ID);
                    case "gliding" ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, GLIDING_POSITIONING_ID);
                    default ->
                            (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(animationTarget, ANIMATION_LAYER_ID);
                };

                if (controller != null && controller.isPlayingTriggeredAnimation()) {
                    controller.removeAllModifiers();
                    if (data.abruptStop()) {
                        controller.stopTriggeredAnimation();
                    } else {
                        Animation animation = PlayerAnimResources.getAnimation(ResourceLocation.fromNamespaceAndPath(MODID, "default.reset"));
                        controller.replaceAnimationWithFade(AbstractFadeModifier.standardFadeIn(10, EasingType.EASE_IN_ELASTIC), animation);
                    }

                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}