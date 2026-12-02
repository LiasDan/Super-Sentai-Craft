package com.liasdan.supersentaicraft.mixin.client;

import com.liasdan.supersentaicraft.items.others.RangerChangerItem;
import com.liasdan.supersentaicraft.network.payload.AttributeChangePayload;
import com.liasdan.supersentaicraft.network.payload.ClimbCollisionPayload;
import com.liasdan.supersentaicraft.world.attribute.Attributes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.PacketDistributor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Objects;

@Mixin(value = LocalPlayer.class, priority = 899)
public class LocalPlayerMixin {
    @Inject(method = "isCrouching", at = @At("HEAD"), cancellable = true)
    public void isCrouching(CallbackInfoReturnable<Boolean> cir) {
        var rider = ((LocalPlayer) (Object) this);
        if (rider.getAttribute(Attributes.IS_TRANSFORMING).getValue() > 0) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    public void post_Tick(CallbackInfo ci) {
        var rider = ((LocalPlayer) (Object) this);
        if (rider.horizontalCollision && Objects.requireNonNull(rider.getAttribute(Attributes.CLIMBING)).getValue() != 0) {
            PacketDistributor.sendToServer(new ClimbCollisionPayload(rider.getStringUUID()));
        }
        if (Minecraft.getInstance().level != null && Minecraft.getInstance().level.isClientSide()) {
            if (rider instanceof LocalPlayer pl && (pl.getAbilities().flying || rider.isFallFlying())) {
                PacketDistributor.sendToServer(new AttributeChangePayload(rider.getStringUUID(), 1.0, rider.xxa, rider.zza));
            } else {
                PacketDistributor.sendToServer(new AttributeChangePayload(rider.getStringUUID(), 0.0, rider.xxa, rider.zza));
            }
        }
    }
}