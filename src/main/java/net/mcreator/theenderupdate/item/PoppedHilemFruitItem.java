package net.mcreator.theenderupdate.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class PoppedHilemFruitItem extends Item {
	public PoppedHilemFruitItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}