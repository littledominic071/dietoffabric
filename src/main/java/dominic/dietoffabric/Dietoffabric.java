package dominic.dietoffabric;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.HashMap;
import java.util.UUID;

public class Dietoffabric implements ModInitializer {

	public static final String MOD_ID = "dietoffabric";
	public static final HashMap<Item, FoodNutrition> foodnutritions = new HashMap<>();

	public static final AttachmentType<PlayerDiet> DIET_DATA = AttachmentRegistry.<PlayerDiet>builder()
			.persistent(PlayerDiet.CODEC)
			.copyOnDeath()
			// Changed .of to .fromNamespaceAndPath
			.buildAndRegister(Identifier.fromNamespaceAndPath(MOD_ID, "diet_stats"));


	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
		registerFoods();

		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			ServerPlayer player = handler.getPlayer();

			PlayerDiet diet = player.getAttached(Dietoffabric.DIET_DATA);

			if (diet != null) {
				diet.updatePlr(player);
				diet.updateHealth();

				// 3. Crucial: 'setAttached' marks the data as "changed" so it saves later
				player.setAttached(Dietoffabric.DIET_DATA, diet);
			}
		});






	}
	public void registerFoods() {
		foodnutritions.put(Items.COOKED_BEEF, new FoodNutrition(2, 0, 0, 0));
		foodnutritions.put(Items.BEEF, new FoodNutrition(1, 0, 0, 0));
		foodnutritions.put(Items.COOKED_CHICKEN, new FoodNutrition(1.5, 0, 0, 0));
		foodnutritions.put(Items.CHICKEN, new FoodNutrition(0.5, 0, 0, 0));
		foodnutritions.put(Items.COOKED_COD, new FoodNutrition(1.5, 0, 0, 0));
		foodnutritions.put(Items.COD, new FoodNutrition(1, 0, 0, 0));
		foodnutritions.put(Items.COOKED_SALMON, new FoodNutrition(1.5, 0, 0, 0));
		foodnutritions.put(Items.SALMON, new FoodNutrition(1, 0, 0, 0));
		foodnutritions.put(Items.COOKED_MUTTON, new FoodNutrition(1, 0, 0, 0));
		foodnutritions.put(Items.MUTTON, new FoodNutrition(0.5, 0, 0, 0));
		foodnutritions.put(Items.COOKED_RABBIT, new FoodNutrition(0.75, 0, 0, 0));
		foodnutritions.put(Items.RABBIT, new FoodNutrition(0.25, 0, 0, 0));
		foodnutritions.put(Items.ROTTEN_FLESH, new FoodNutrition(0.2, 0, 0, 0));
		foodnutritions.put(Items.BAKED_POTATO, new FoodNutrition(0, 1.5, 0, 0));
		foodnutritions.put(Items.POTATO, new FoodNutrition(0, 1, 0, 0));
		foodnutritions.put(Items.POISONOUS_POTATO, new FoodNutrition(0, 0.5, 0, 0));
		foodnutritions.put(Items.CARROT, new FoodNutrition(0, 1, 0, 0));
		foodnutritions.put(Items.GOLDEN_CARROT, new FoodNutrition(0, 1.5, 0, 0));
		foodnutritions.put(Items.BEETROOT, new FoodNutrition(0, 0.5, 0, 0));
		foodnutritions.put(Items.BEETROOT_SOUP, new FoodNutrition(0, 1, 0, 0));
		foodnutritions.put(Items.BREAD, new FoodNutrition(0, 0, 0, 2));
		foodnutritions.put(Items.APPLE, new FoodNutrition(0, 0, 1, 0));
		foodnutritions.put(Items.GOLDEN_APPLE, new FoodNutrition(0, 0, 1.5, 0));
		foodnutritions.put(Items.ENCHANTED_GOLDEN_APPLE, new FoodNutrition(0, 0, 2, 0));
		foodnutritions.put(Items.SWEET_BERRIES, new FoodNutrition(0, 0, 0.5, 0));
		foodnutritions.put(Items.GLOW_BERRIES, new FoodNutrition(0, 0, 1, 0));
		foodnutritions.put(Items.CHORUS_FRUIT, new FoodNutrition(0, 0, 1, 0));
		foodnutritions.put(Items.MELON_SLICE, new FoodNutrition(0, 0, 1, 0));
		foodnutritions.put(Items.CAKE, new FoodNutrition(0, 0, 0, 0));
		foodnutritions.put(Items.COOKIE, new FoodNutrition(0, 0, 0, 0));
		foodnutritions.put(Items.HONEY_BOTTLE, new FoodNutrition(0, 0, 0, 0));
		foodnutritions.put(Items.SPIDER_EYE, new FoodNutrition(0, 0, 0, 0));
		foodnutritions.put(Items.DRIED_KELP, new FoodNutrition(0, 0, 0, 0));
		foodnutritions.put(Items.PUFFERFISH, new FoodNutrition(0, 0, 0, 0));
		foodnutritions.put(Items.MUSHROOM_STEW, new FoodNutrition(0, 0, 0, 0));
		foodnutritions.put(Items.RABBIT_STEW, new FoodNutrition(0, 0, 0, 0));
		foodnutritions.put(Items.SUSPICIOUS_STEW, new FoodNutrition(0, 0, 0, 0));
	}
}