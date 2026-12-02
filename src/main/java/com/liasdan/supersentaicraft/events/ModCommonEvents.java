package com.liasdan.supersentaicraft.events;

import java.util.List;
import java.util.Objects;

import com.liasdan.supersentaicraft.client.KeyBindings;
import com.liasdan.supersentaicraft.effect.EffectCore;
import com.liasdan.supersentaicraft.entity.MobsCore;
import com.liasdan.supersentaicraft.entity.ally.DatasEntity;
import com.liasdan.supersentaicraft.entity.ally.ZubaanEntity;
import com.liasdan.supersentaicraft.entity.boss.*;
import com.liasdan.supersentaicraft.entity.footsoldier.*;

import com.liasdan.supersentaicraft.items.OtherItems;
import com.liasdan.supersentaicraft.items.others.RangerChangerItem;
import com.liasdan.supersentaicraft.items.sentai_10.denziman.DenziPunchItem;
import com.liasdan.supersentaicraft.network.payload.AbilityKeyPayload;
import com.liasdan.supersentaicraft.world.attribute.Attributes;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import static com.liasdan.supersentaicraft.world.attribute.Attributes.*;

public class ModCommonEvents {

	public static class CommonEvents {

		@SubscribeEvent
		public void onEntityTick(EntityTickEvent.Post event) {
			if (event.getEntity() instanceof LivingEntity livingEntity) {
				if (livingEntity.getAttribute(WIND).getBaseValue() > 0) {
					livingEntity.getAttribute(WIND).setBaseValue(livingEntity.getAttribute(WIND).getValue() - 1);
				} else if (livingEntity.getAttribute(WIND).getValue() < 0) {
					livingEntity.getAttribute(WIND).setBaseValue(0);
				}

				if (livingEntity.level().isClientSide()) {
					float X = 0;
					float Z = 0;

					if (livingEntity instanceof Mob mob) {
						if (livingEntity.getDeltaMovement().x != 0 || livingEntity.getDeltaMovement().z != 0) {
							X = mob.getViewXRot(1);
							Vec3 look = livingEntity.getLookAngle();
							if (look.x > 0 & livingEntity.getDeltaMovement().x > 0) Z = 1;
							else if (look.z > 0 & livingEntity.getDeltaMovement().z > 0) Z = 1;
							else if (look.x < 0 & livingEntity.getDeltaMovement().x < 0) Z = 1;
							else if (look.z < 0 & livingEntity.getDeltaMovement().z < 0) Z = 1;
							else Z = -1;
						}

						if (livingEntity.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RangerChangerItem belt) {
							livingEntity.getAttribute(BALL_ROT_OLD).setBaseValue(livingEntity.getAttribute(BALL_ROT).getBaseValue());
							livingEntity.getAttribute(WHEEL_ROT_OLD).setBaseValue(livingEntity.getAttribute(WHEEL_ROT).getBaseValue());
							livingEntity.getAttribute(CAPE_ROT_OLD).setBaseValue(livingEntity.getAttribute(CAPE_ROT).getBaseValue());

							if (belt.hasCape(livingEntity.getItemBySlot(EquipmentSlot.FEET))) {
								float cape = (float) livingEntity.getAttribute(CAPE_ROT).getBaseValue();
								float ball = 0;

								if (Z > 0 & cape > -0.7 & !livingEntity.isSwimming())
									cape = cape - 0.01f - (livingEntity.getSpeed() / 10);
								else if (Z > 0 & cape > -0.7 & !livingEntity.isSwimming()) {
									cape = 0;
								} else if (X == 0 & Z < 0 & cape < 0) {
									cape = cape + 0.2f;
								} else if (X == 0 & Z == 0 & cape < 0 & X == 0 || X == 0 & Z == 0 & cape < -0.7
										|| X == 0 & cape < 0 & livingEntity.isSwimming()) {
									cape = cape + 0.02f;
								}
								if (X > 0) {
									ball = 0.2f;
									if (Z == 0 & cape > -0.7)
										cape = cape - 0.02f - (livingEntity.getSpeed() / 10);
								}
								if (X < 0) {
									ball = -0.2f;
									if (Z == 0 & cape > -0.7)
										cape = cape - 0.02f - (livingEntity.getSpeed() / 10);
								}

								livingEntity.getAttribute(Attributes.BALL_ROT).setBaseValue(ball);
								livingEntity.getAttribute(Attributes.CAPE_ROT).setBaseValue(cape);
							}
							if (RangerChangerItem.getFormItem(livingEntity.getItemBySlot(EquipmentSlot.FEET), 1).getIsBike()) {
								float wheel = 0;
								if (Z > 0) wheel = -0.1f;
								if (Z < 0) wheel = 0.1f;
								livingEntity.getAttribute(WHEEL_ROT).setBaseValue(livingEntity.getAttribute(WHEEL_ROT).getBaseValue() + wheel);
								float ball = 0;
								if (X > 0) {
									ball = 0.5f;
								}
								if (X < 0) {
									ball = -0.5f;
								}
								livingEntity.getAttribute(BALL_ROT).setBaseValue(ball);
								livingEntity.getAttribute(WHEEL_ROT).setBaseValue(livingEntity.getAttribute(WHEEL_ROT).getBaseValue() + wheel);
							}
						}
					} else if (livingEntity instanceof Player) {
						Objects.requireNonNull(livingEntity.getAttribute(Attributes.BALL_ROT_OLD)).setBaseValue(Objects.requireNonNull(livingEntity.getAttribute(Attributes.BALL_ROT)).getBaseValue());
						Objects.requireNonNull(livingEntity.getAttribute(Attributes.WHEEL_ROT_OLD)).setBaseValue(Objects.requireNonNull(livingEntity.getAttribute(Attributes.WHEEL_ROT)).getBaseValue());
						Objects.requireNonNull(livingEntity.getAttribute(Attributes.CAPE_ROT_OLD)).setBaseValue(Objects.requireNonNull(livingEntity.getAttribute(Attributes.CAPE_ROT)).getBaseValue());
						Objects.requireNonNull(livingEntity.getAttribute(Attributes.BALL_ROT)).setBaseValue(Objects.requireNonNull(livingEntity.getAttribute(BALL_ROT_NEXT)).getBaseValue());
						Objects.requireNonNull(livingEntity.getAttribute(Attributes.WHEEL_ROT)).setBaseValue(Objects.requireNonNull(livingEntity.getAttribute(WHEEL_ROT_NEXT)).getBaseValue());
						Objects.requireNonNull(livingEntity.getAttribute(Attributes.CAPE_ROT)).setBaseValue(Objects.requireNonNull(livingEntity.getAttribute(CAPE_ROT_NEXT)).getBaseValue());
					}
				}
				if (livingEntity.getAttribute(IS_TRANSFORMING).getBaseValue() != 0)
					livingEntity.getAttribute(IS_TRANSFORMING).setBaseValue(livingEntity.getAttribute(IS_TRANSFORMING).getBaseValue() - 1);
				if (livingEntity.getAttribute(IS_TRANSFORMING).getBaseValue() <= 0)
					livingEntity.getAttribute(IS_TRANSFORMING).setBaseValue(0);

				if (!(event.getEntity() instanceof Player) && !livingEntity.level().isClientSide()
						&& livingEntity.getAttribute(Attributes.CLIMBING).getValue() != 0) {
					if (livingEntity.horizontalCollision) {
						Vec3 initialVec = livingEntity.getDeltaMovement();
						Vec3 climbVec = new Vec3(initialVec.x, 0.1D * (livingEntity.getAttribute(Attributes.CLIMBING).getValue()), initialVec.z);
						livingEntity.setDeltaMovement(climbVec.scale(0.97D));
					}
				}
			}
		}

		@SubscribeEvent
		public void addCustomTrades(VillagerTradesEvent event) {
			if (event.getType() == VillagerProfession.LIBRARIAN) {
				Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();
				ItemStack stack = new ItemStack(OtherItems.SUPER_SENTAI_BOOK.get(), 1);
				int villagerLevel = 1;

				trades.get(villagerLevel).add((trader, rand) -> new MerchantOffer(
						new ItemCost(Items.EMERALD, 2),
						stack, 10, 8, 0.02F));
			}
		}
	}

	@SubscribeEvent
	public void riderVisibility(LivingEvent.LivingVisibilityEvent event) {
		if (event.getEntity().getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RangerChangerItem belt
				&& belt.isTransformed(event.getEntity()) && event.getEntity().hasEffect(MobEffects.INVISIBILITY)) {
			event.modifyVisibility(event.getVisibilityModifier() * 0.1);
		}
	}

	@SubscribeEvent
	public static void entityAttributeEvent(EntityAttributeCreationEvent event) {
		event.put(MobsCore.ZOLDERS.get(), ZoldersEntity.setAttributes().build());

		event.put(MobsCore.CRIMERS.get(), CrimersEntity.setAttributes().build());

		event.put(MobsCore.CUTMEN.get(), CutmenEntity.setAttributes().build());

		event.put(MobsCore.DUSTLERS.get(), DustlersEntity.setAttributes().build());

		event.put(MobsCore.MACHINEMEN.get(), MachinemenEntity.setAttributes().build());

		event.put(MobsCore.UNGLERS.get(), UnglersEntity.setAttributes().build());

		event.put(MobsCore.ULARS.get(), UlarsEntity.setAttributes().build());
		event.put(MobsCore.ULAR_CAPTAIN.get(), UlarCaptainEntity.setAttributes().build());

		event.put(MobsCore.WUMPERS.get(), WumpersEntity.setAttributes().build());
		event.put(MobsCore.SIGNALMAN_EVIL.get(), SignalmanEvilEntity.setAttributes().build());

		event.put(MobsCore.KUNEKUNES.get(), KunekunesEntity.setAttributes().build());
		event.put(MobsCore.NEZIRANGER.get(), NezirangerEntity.setAttributes().build());

		event.put(MobsCore.YARTOTS.get(), YartotsEntity.setAttributes().build());
		event.put(MobsCore.BLACK_KNIGHT.get(), BlackKnightEntity.setAttributes().build());

		event.put(MobsCore.IMPS.get(), ImpsEntity.setAttributes().build());

		event.put(MobsCore.ORGETTES.get(), OrgettesEntity.setAttributes().build());
		event.put(MobsCore.DUKE_ORG_ROUKI.get(), DukeOrgRoukiEntity.setAttributes().build());

        event.put(MobsCore.CURSES.get(), CursesEntity.setAttributes().build());
        event.put(MobsCore.JARYUU.get(), JaryuuEntity.setAttributes().build());
        event.put(MobsCore.RYUUWON.get(), RyuuwonEntity.setAttributes().build());
        event.put(MobsCore.ZUBAAN.get(), ZubaanEntity.setAttributes().build());

		event.put(MobsCore.NANASHIS.get(), NanashisEntity.setAttributes().build());
		event.put(MobsCore.GEDOU_SHINKEN_RED.get(), GedouShinkenRedEntity.setAttributes().build());

		event.put(MobsCore.BEEBES.get(), BeebesEntity.setAttributes().build());
		event.put(MobsCore.DARK_GOSEI_KNIGHT.get(), DarkGoseiKnightEntity.setAttributes().build());
		event.put(MobsCore.DATAS.get(), DatasEntity.setAttributes().build());

		event.put(MobsCore.BUGLERS.get(), BuglersEntity.setAttributes().build());
		event.put(MobsCore.DARK_BUSTER.get(), DarkBusterEntity.setAttributes().build());

		event.put(MobsCore.PORDERMEN.get(), PordermenEntity.setAttributes().build());

		event.put(MobsCore.DRUNNS.get(), DrunnsEntity.setAttributes().build());
		event.put(MobsCore.GAISOULG.get(), GaisoulgEntity.setAttributes().build());
		event.put(MobsCore.RYUSOUL_MORIA.get(), RyusoulMoriaEntity.setAttributes().build());

		event.put(MobsCore.SANAGIMS.get(), SanagimsEntity.setAttributes().build());
		event.put(MobsCore.OH_KUWAGATA_OHGER.get(), OhKuwagataOhgerEntity.setAttributes().build());

		event.put(MobsCore.NEJIRETTAS.get(), NejirettasEntity.setAttributes().build());
	}

	@SubscribeEvent
	public static void entitySpawnRestriction(RegisterSpawnPlacementsEvent event) {
		event.register(MobsCore.ZOLDERS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.CRIMERS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.CUTMEN.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.DUSTLERS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.MACHINEMEN.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.UNGLERS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.ULARS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.WUMPERS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.KUNEKUNES.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.YARTOTS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.IMPS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.ORGETTES.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(MobsCore.CURSES.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(MobsCore.JARYUU.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

        event.register(MobsCore.NANASHIS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.BEEBES.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.BUGLERS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.PORDERMEN.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.DRUNNS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.SANAGIMS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);

		event.register(MobsCore.NEJIRETTAS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
	}
}