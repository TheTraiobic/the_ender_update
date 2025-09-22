package net.mcreator.theenderupdate.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class EndOpalItem extends Item {
	public EndOpalItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}