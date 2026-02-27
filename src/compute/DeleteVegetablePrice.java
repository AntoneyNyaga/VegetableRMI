package compute;

public class DeleteVegetablePrice implements Task {

    private String name;

    public DeleteVegetablePrice(String name) {
        this.name = name;
    }

    @Override
    public Object execute() {

        if (VegetableComputeEngine.vegetableTable.containsKey(name)) {
            VegetableComputeEngine.vegetableTable.remove(name);
            return "Vegetable deleted successfully.";
        }

        return "Vegetable not found.";
    }
}
