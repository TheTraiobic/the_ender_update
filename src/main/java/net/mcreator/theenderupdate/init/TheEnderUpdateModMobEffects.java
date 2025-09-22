/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.theenderupdate.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.effect.MobEffect;

import net.mcreator.theenderupdate.potion.HilemMobEffect;
import net.mcreator.theenderupdate.TheEnderUpdateMod;

public class TheEnderUpdateModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, TheEnderUpdateMod.MODID);
	public static final RegistryObject<MobEffect> HILEM = REGISTRY.register("hilem", () -> new HilemMobEffect());
}