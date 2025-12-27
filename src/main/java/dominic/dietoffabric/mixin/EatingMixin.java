package dominic.dietoffabric.mixin;

import dominic.dietoffabric.Dietoffabric;
import dominic.dietoffabric.PlayerDiet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class EatingMixin {

    // Target the method that actually handles the "finish" logic
    @Inject(method = "finishUsingItem", at = @At("HEAD"))
    private void onFinishEating(ItemStack stack, Level level, LivingEntity user, CallbackInfoReturnable<ItemStack> cir) {
        // Check if the entity eating is a player and we are on the server
        if (user instanceof ServerPlayer player && !level.isClientSide()) {

            // Access your HashMap using the Player's UUID
            PlayerDiet diet = Dietoffabric.playerDiets.get(player.getUUID());

            if (diet != null && stack.get(DataComponents.FOOD) != null) {
                // Logic: Check what was eaten and update the HashMap
                String itemName = stack.getItem().toString();
                System.out.println(player.getName().getString() + " ate: " + itemName);

                if (Dietoffabric.foodnutritions.containsKey(stack.getItem())) {
                    diet.update(Dietoffabric.foodnutritions.get(stack.getItem()));
                }

            }
        }
    }
}