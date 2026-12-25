package com.cazsius.solcarrot.datagen;

import com.cazsius.solcarrot.item.SOLCarrotItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber
public class SOLDatagen {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.recipe(SOLRecipeProvider::new);
	}

	public static class SOLRecipeProvider extends RecipeProvider {

		public SOLRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
			super(recipeOutput, advancementOutput);
		}

		@Override
		protected void buildRecipes() {
			shapeless(RecipeCategory.MISC, SOLCarrotItems.FOOD_BOOK.get())
					.requires(Items.BOOK)
					.requires(Items.CARROT)
					.unlockedBy("has_book", has(Items.BOOK))
					.unlockedBy("has_carrot", has(Items.CARROT))
					.save(output);
		}
	}
}
