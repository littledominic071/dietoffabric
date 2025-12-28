package dominic.dietoffabric;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;

import net.minecraft.network.chat.Component;

public class PlayerDiet {
    private double protein;
    private double veggie;
    private double fruit;
    private double grain;
    private double sugar;
    private ServerPlayer plr;
    private final double decreaseModifier = 0.25;
    private final double maxNutrition = 5;
    private final int maximumHealth = 40;
    private final int minimumHealth = 5;


    public void sendActionbarUpdate() {
        Component message = Component.literal("Protein: ").withColor(0xff9625)
                .append(Component.literal((int)(this.protein * 100 / maxNutrition) + "% ").withColor(0xFFFFFF))
                .append(Component.literal("| Veggie: ").withColor(0x38ff3e))
                .append(Component.literal((int)(this.veggie * 100 / maxNutrition) + "%").withColor(0xFFFFFF))
                .append(Component.literal("| Fruit: ").withColor(0xff1f1f))
                .append(Component.literal((int)(this.fruit * 100 / maxNutrition) + "%").withColor(0xFFFFFF))
                .append(Component.literal("| Grain: ").withColor(0xfff855))
                .append(Component.literal((int)(this.grain * 100 / maxNutrition) + "%").withColor(0xFFFFFF))
                .append(Component.literal("| Sugar: ").withColor(0xff93e6))
                .append(Component.literal((int)(this.sugar * 100 / maxNutrition) + "%").withColor(0xFFFFFF));
        plr.sendSystemMessage(message, true);
    }



    public static final Codec<PlayerDiet> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.DOUBLE.fieldOf("protein").forGetter(d -> d.protein),
                    Codec.DOUBLE.fieldOf("veggie").forGetter(d -> d.veggie),
                    Codec.DOUBLE.fieldOf("fruit").forGetter(d -> d.fruit),
                    Codec.DOUBLE.fieldOf("grain").forGetter(d -> d.grain),
                    Codec.DOUBLE.fieldOf("sugar").forGetter(d -> d.sugar)
            ).apply(instance, (p, v, f, g, s) -> new PlayerDiet(null, p, v, f, g, s))
    );

    public PlayerDiet(ServerPlayer plr) {
        this.plr = plr;
        protein = 2.5;
        veggie = 2.5;
        fruit = 2.5;
        grain = 2.5;
        sugar = 0;
    }
    public PlayerDiet(ServerPlayer plr, double protein, double veggie, double fruit, double grain, double sugar) {
        this.plr = plr;
        this.protein = protein;
        this.veggie = veggie;
        this.fruit = fruit;
        this.grain = grain;
        this.sugar = sugar;
    }
    public void update(FoodNutrition val) {

        protein += val.getProtein();
        veggie  += val.getVeggie();
        fruit   += val.getFruit();
        grain   += val.getGrain();
        sugar   += val.getSugar();

        protein -= decreaseModifier;
        veggie  -= decreaseModifier;
        fruit   -= decreaseModifier;
        grain   -= decreaseModifier;
        sugar   -= decreaseModifier;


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
        if (sugar > maxNutrition) {
            sugar = maxNutrition;
        }
        if (protein < 0) {
            protein = 0;
        }
        if (veggie < 0) {
            veggie = 0;
        }
        if (fruit < 0) {
            fruit = 0;
        }
        if (grain < 0) {
            grain = 0;
        }
        if (sugar < 0) {
            sugar = 0;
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
        double sum = protein + veggie + fruit + grain + sugar;
        double ratio = sum / (maxNutrition * 5);
        double health = (ratio * (maximumHealth-minimumHealth)) + minimumHealth;
        return Math.round(health);

    }
    public void updatePlr(ServerPlayer plr) {
        this.plr = plr;
    }



}
