package compute;

import java.rmi.RemoteException;

public class AddVegetablePrice implements Task {

    private String name;
    private double price;

    public AddVegetablePrice(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public Object execute() throws RemoteException {
        VegetableComputeEngine.vegetableTable.put(name, price);
        return "Vegetable added successfully.";
    }
}
