package dominic.dietoffabric;

public class FoodNutrition {
    private double protein;
    private double veggie;
    private double fruit;
    private double grain;

    public FoodNutrition() {
        protein = 0;
        veggie = 0;
        fruit = 0;
        grain = 0;
    }
    public FoodNutrition(double protein, double veggie, double fruit, double grain) {
        this.protein = protein;
        this.veggie = veggie;
        this.fruit = fruit;
        this. grain = grain;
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
}
