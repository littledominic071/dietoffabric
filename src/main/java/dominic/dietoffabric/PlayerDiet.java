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
    private ServerPlayer plr;
    private final double decreaseModifier = 0.25;
    private final double maxNutrition = 5;
    private final int maximumHealth = 30;
    private final int minimumHealth = 5;


    public void sendActionbarUpdate() {
        // 0xFF5555 is Red, 0x55FF55 is Green, 0xFFFFFF is White
        Component message = Component.literal("Protein: ").withColor(0xFF5555)
                .append(Component.literal((int)(this.protein * 100 / maxNutrition) + "% ").withColor(0xFFFFFF))
                .append(Component.literal("| Veggie: ").withColor(0x55FF55))
                .append(Component.literal((int)(this.veggie * 100 / maxNutrition) + "%").withColor(0xFFFFFF))
                .append(Component.literal("| Fruit: ").withColor(0x55FF55))
                .append(Component.literal((int)(this.fruit * 100 / maxNutrition) + "%").withColor(0xFFFFFF))
                .append(Component.literal("| Grain: ").withColor(0x55FF55))
                .append(Component.literal((int)(this.grain * 100 / maxNutrition) + "%").withColor(0xFFFFFF));
        plr.sendSystemMessage(message, true);
    }



    public static final Codec<PlayerDiet> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.DOUBLE.fieldOf("protein").forGetter(d -> d.protein),
                    Codec.DOUBLE.fieldOf("veggie").forGetter(d -> d.veggie),
                    Codec.DOUBLE.fieldOf("fruit").forGetter(d -> d.fruit),
                    Codec.DOUBLE.fieldOf("grain").forGetter(d -> d.grain)
            ).apply(instance, (p, v, f, g) -> new PlayerDiet(null, p, v, f, g))
    );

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
        return Math.round(health);

    }
    public void updatePlr(ServerPlayer plr) {
        this.plr = plr;
    }



}
