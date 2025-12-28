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

    @Inject(method = "finishUsingItem", at = @At("HEAD"))
    private void onFinishEating(ItemStack stack, Level level, LivingEntity user, CallbackInfoReturnable<ItemStack> cir) {
        if (user instanceof ServerPlayer player && !level.isClientSide()) {


            PlayerDiet diet = player.getAttached(Dietoffabric.DIET_DATA);
            if (diet == null) {
                diet = new PlayerDiet(player);
                player.setAttached(Dietoffabric.DIET_DATA, diet);
            }

            if (stack.get(DataComponents.FOOD) != null) {

                if (Dietoffabric.foodnutritions.containsKey(stack.getItem())) {
                    diet.updatePlr(player);
                    diet.update(Dietoffabric.foodnutritions.get(stack.getItem()));
                    player.setAttached(Dietoffabric.DIET_DATA, diet);
                    diet.sendActionbarUpdate();
                }

            }
        }
    }
}