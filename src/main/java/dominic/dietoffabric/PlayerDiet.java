package dominic.dietoffabric;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;

public class PlayerDiet {
    private double protein;
    private double veggie;
    private double fruit;
    private double grain;
    private ServerPlayer plr;
    private final double decreaseModifier = 0.25;
    private final double maxNutrition = 5;
    private final int maximumHealth = 20;
    private final int minimumHealth = 5;

    public PlayerDiet(ServerPlayer plr) {
        this.plr = plr;
        protein = 2.5;
        veggie = 2.5;
        fruit = 2.5;
        grain = 2.5;
    }
    public PlayerDiet(ServerPlayer plr, double protein, double veggie, double fruit, double grain) {
        this.plr = plr;
        this.protein = protein;
        this.veggie = veggie;
        this.fruit = fruit;
        this.grain = grain;
    }
    public void update(FoodNutrition val) {
        protein += val.getProtein();
        veggie  += val.getVeggie();
        fruit   += val.getFruit();
        grain   += val.getGrain();
        protein -= decreaseModifier;
        veggie  -= decreaseModifier;
        fruit   -= decreaseModifier;
        grain   -= decreaseModifier;
        if (protein > maxNutrition) {
            protein = maxNutrition;
        }
        if (veggie > maxNutrition) {
            veggie = maxNutrition;
        }
        if (fruit > maxNutrition) {
            fruit = maxNutrition;
        }
        if (grain > maxNutrition) {
            grain = maxNutrition;
        }
        if (protein < maxNutrition) {
            protein = 0;
        }
        if (veggie < maxNutrition) {
            veggie = 0;
        }
        if (fruit < maxNutrition) {
            fruit = 0;
        }
        if (grain < maxNutrition) {
            grain = 0;
        }
        updateHealth();
    }
    public void updateHealth() {
        AttributeInstance maxHealthAttr = plr.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealthAttr != null) {
            maxHealthAttr.setBaseValue(maxHealth());
        }
    }

    public double maxHealth() {
        double sum = protein + veggie + fruit + grain;
        double ratio = sum / (maxNutrition * 4);
        double health = (ratio * (maximumHealth-minimumHealth)) + minimumHealth;
        return Math.round(health * 2.0) / 2.0;

    }
    public void updatePlr(ServerPlayer plr) {
        this.plr = plr;
    }
    public void writeNBT(CompoundTag nbt) {
        nbt.putDouble("protein", protein);
        nbt.putDouble("veggie", veggie);
        nbt.putDouble("fruit", fruit);
        nbt.putDouble("grain", grain);
    }
    public void readNBT(CompoundTag nbt) {
        protein = nbt.getDouble("protein").orElse(2.5);
        veggie = nbt.getDouble("veggie").orElse(2.5);
        fruit = nbt.getDouble("fruit").orElse(2.5);
        grain = nbt.getDouble("grain").orElse(2.5);
    }




}
