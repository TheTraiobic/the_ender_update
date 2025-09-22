package net.mcreator.theenderupdate.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.theenderupdate.init.TheEnderUpdateModMobEffects;

public class HilemFruitConsumedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(TheEnderUpdateModMobEffects.HILEM.get(), 200, 1));
	}
}