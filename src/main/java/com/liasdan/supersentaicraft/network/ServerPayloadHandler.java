package com.liasdan.supersentaicraft.network;

import com.liasdan.supersentaicraft.abilities.AbilityUtil;
import com.liasdan.supersentaicraft.items.others.RangerChangerItem;
import com.liasdan.supersentaicraft.network.payload.*;
import com.liasdan.supersentaicraft.world.attribute.Attributes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.Objects;
import java.util.UUID;

import static com.liasdan.supersentaicraft.attachments.AttachmentTypes.*;
import static com.liasdan.supersentaicraft.util.AnimationUtil.canPose;
import static com.liasdan.supersentaicraft.util.AnimationUtil.stopPosing;

public class ServerPayloadHandler {

    public static void handleAbilityKeyPress(final AbilityKeyPayload data, final IPayloadContext context) {
        Player player = context.player();

        if (player.isSpectator()) {
            return;
        }

        switch (data.key()) {
            case 1:
                Objects.requireNonNull(player.getAttribute(Attributes.HELD_ABILITY_KEY_ONE)).setBaseValue(1);
                break;
            case 2:
                Objects.requireNonNull(player.getAttribute(Attributes.HELD_ABILITY_KEY_TWO)).setBaseValue(1);
                break;
            case 3:
                Objects.requireNonNull(player.getAttribute(Attributes.HELD_ABILITY_KEY_ONE)).setBaseValue(0);
                return;
            case 4:
                Objects.requireNonNull(player.getAttribute(Attributes.HELD_ABILITY_KEY_TWO)).setBaseValue(0);
                return;
        }

        boolean costMeter = (!player.isCreative())
                && (!(player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RangerChangerItem driverItem)
                || !driverItem.isTransformed(player));

        if (!player.level().isClientSide() && player.getData(USED_ABILITY).isEmpty() && player.getData(ABILITY_COOLDOWN) < 1
                && (player.getAttribute(Attributes.ABILITY_METER).getValue() > 0) || !costMeter) {
            var abilityList = AbilityUtil.getAbility(player, data.key());
            if (!abilityList.isEmpty()) {
                String ability = abilityList.getFirst().toLowerCase().substring(1);
                AbilityUtil.calculateAbility(player, ability);
            }
        }
    }

    public static void handlePoseKeyPress(final PoseKeyPayload data, final IPayloadContext context) {
        Player rider = context.player();
        if (rider.getData(IS_POSING)) {
            rider.setData(IS_POSING, false);
            stopPosing(rider);
        } else {
            if (canPose(rider) && !(rider.walkAnimation.isMoving()) && !(Math.abs(rider.getX() - rider.xOld) > 0.05 || Math.abs(rider.getZ() - rider.zOld) > 0.05)) {
                rider.setData(IS_POSING, true);
                if (Objects.requireNonNull(rider.getAttribute(Attributes.POSE_MODEL_MODIFIER)).getValue() < 1) {
                    Objects.requireNonNull(rider.getAttribute(Attributes.POSE_MODEL_MODIFIER)).setBaseValue(1);
                } else {
                    Objects.requireNonNull(rider.getAttribute(Attributes.POSE_MODEL_MODIFIER)).setBaseValue(0);
                }
                PacketDistributor.sendToAllPlayers(new StartPosePayload("", rider.getStringUUID()));
            }
        }
    }

    public static void handleAttributeChange(final AttributeChangePayload data, final IPayloadContext context) {
        if (context.player().level().getPlayerByUUID(UUID.fromString(data.id())) != null) {
            if (context.player().getStringUUID().equals(data.id())) {
                Objects.requireNonNull(Objects.requireNonNull(context.player().level().getPlayerByUUID(UUID.fromString(data.id()))).getAttribute(Attributes.WINGS_OUT)).setBaseValue(data.valueChange());

                Player rider =context.player().level().getPlayerByUUID(UUID.fromString(data.id()));
                float Z = data.z();
                float X = data.x();

                if (rider.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RangerChangerItem belt) {

                    if (belt.hasCape(rider.getItemBySlot(EquipmentSlot.FEET))) {
                        double cape = Objects.requireNonNull(rider.getAttribute(Attributes.CAPE_ROT_NEXT)).getBaseValue();
                        double ball = 0;
                        if (Z > 0 & cape > -0.7 & !rider.isSwimming()) {
                            cape = cape - 0.01f - (rider.getSpeed() / 10);
                        } else if (Z > 0 & cape > -0.7 & !rider.isSwimming()) {
                            cape = 0;
                        } else if (X == 0 & Z < 0 & cape < 0) {
                            cape = cape + 0.2f;
                        } else if (X == 0 & Z == 0 & cape < 0 & X == 0 || X == 0 & cape < 0 & rider.isSwimming()) {
                            cape = cape + 0.02f;
                        }
                        if (X > 0) {
                            ball = 0.2f;
                            if (Z == 0 & cape > -0.7) {
                                cape = cape - 0.02f - (rider.getSpeed() / 10);
                            }
                        }
                        if (X < 0) {
                            ball = -0.2f;
                            if (Z == 0 & cape > -0.7) {
                                cape = cape - 0.02f - (rider.getSpeed() / 10);
                            }
                        }
                        if (rider.fallDistance > 0 & !rider.isSwimming() & cape > -2) {
                            cape = cape - 0.05f;
                        }

                        Objects.requireNonNull(rider.getAttribute(Attributes.BALL_ROT_NEXT)).setBaseValue(ball);
                        Objects.requireNonNull(rider.getAttribute(Attributes.CAPE_ROT_NEXT)).setBaseValue(cape);

                       }
//                    if (belt.hasBikeForm(rider.getItemBySlot(EquipmentSlot.FEET))) {
//                        float wheel = 0;
//                        if (Z > 0) {
//                            wheel = -0.1f;
//                        }
//                        if (Z < 0) {
//                            wheel = 0.1f;
//                        }
//                        Objects.requireNonNull(rider.getAttribute(KRCAttributes.WHEEL_ROT_NEXT)).setBaseValue(Objects.requireNonNull(rider.getAttribute(KRCAttributes.WHEEL_ROT_NEXT)).getBaseValue() + wheel);
//                        float ball = 0;
//                        if (X > 0) {
//                            ball = 0.5f;
//                            if (Z == 0) {
//                                wheel = -0.1f;
//                            }
//                        }
//                        if (X < 0) {
//                            ball = -0.5f;
//                            if (Z == 0) {
//                                wheel = -0.1f;
//                            }
//                        }
//                        Objects.requireNonNull(rider.getAttribute(KRCAttributes.BALL_ROT_NEXT)).setBaseValue(ball);
//                        Objects.requireNonNull(rider.getAttribute(KRCAttributes.WHEEL_ROT_NEXT)).setBaseValue(Objects.requireNonNull(rider.getAttribute(KRCAttributes.WHEEL_ROT_NEXT)).getBaseValue() + wheel);
//
//                    }
                    PacketDistributor.sendToAllPlayers(new AttributeChangeClientPayload(data.id(), Objects.requireNonNull(rider.getAttribute(Attributes.BALL_ROT_NEXT)).getBaseValue(), Objects.requireNonNull(rider.getAttribute(Attributes.WHEEL_ROT_NEXT)).getBaseValue(), Objects.requireNonNull(rider.getAttribute(Attributes.CAPE_ROT_NEXT)).getBaseValue()));
                }
            }
        }
    }

    public static void handleClimbing(final ClimbCollisionPayload data, final IPayloadContext context) {
        if (context.player().level().getPlayerByUUID(UUID.fromString(data.id())) instanceof LivingEntity entity) {
            Vec3 initialVec = entity.getDeltaMovement();
            Vec3 climbVec = new Vec3(initialVec.x, 0.1D * (entity.getAttribute(Attributes.CLIMBING).getValue()), initialVec.z);
            entity.setDeltaMovement(climbVec.scale(0.97D));
            entity.hurtMarked = true;
        }
    }
}