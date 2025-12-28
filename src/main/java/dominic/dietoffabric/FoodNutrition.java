package dominic.dietoffabric;

public class FoodNutrition {
    private final double protein;
    private final double veggie;
    private final double fruit;
    private final double grain;
    private final double sugar;

    public FoodNutrition() {
        protein = 0;
        veggie = 0;
        fruit = 0;
        grain = 0;
        sugar = 0;
    }
    public FoodNutrition(double protein, double veggie, double fruit, double grain, double sugar) {
        this.protein = protein;
        this.veggie = veggie;
        this.fruit = fruit;
        this.grain = grain;
        this.sugar = sugar;
    }


    public double getProtein() {
        return protein;
    }
    public double getVeggie() {
        return veggie;
    }
    public double getFruit() {
        return fruit;
    }
    public double getGrain() {
        return grain;
    }
    public double getSugar() {
        return sugar;
    }
}
