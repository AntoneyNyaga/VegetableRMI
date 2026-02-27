package compute;

public class CalVegetableCost implements Task {

    private String name;
    private double quantity;

    public CalVegetableCost(String name, double quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    @Override
    public Object execute() {

        if (VegetableComputeEngine.vegetableTable.containsKey(name)) {
            double price = VegetableComputeEngine.vegetableTable.get(name);
            double total = price * quantity;
            return "Total cost: " + total;
        }

        return "Vegetable not found.";
    }
}
