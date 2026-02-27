package compute;

public class UpdateVegetablePrice implements Task {

    private String name;
    private double price;

    public UpdateVegetablePrice(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public Object execute() {

        if (VegetableComputeEngine.vegetableTable.containsKey(name)) {
            VegetableComputeEngine.vegetableTable.put(name, price);
            return "Vegetable updated successfully.";
        }

        return "Vegetable not found.";
    }
}
