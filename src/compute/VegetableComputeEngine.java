package compute;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;

public class VegetableComputeEngine extends UnicastRemoteObject implements Compute {

    private static HashMap<String, Double> vegetableTable = new HashMap<>();

    protected VegetableComputeEngine() throws Exception {
        super();
    }

    @Override
    public String executeTask(String taskType, String name, double price) {

        switch (taskType) {
            case "add":
                vegetableTable.put(name, price);
                return "Vegetable added successfully.";

            case "update":
                vegetableTable.put(name, price);
                return "Vegetable updated successfully.";

            case "delete":
                vegetableTable.remove(name);
                return "Vegetable deleted successfully.";

            case "calculate":
                if (vegetableTable.containsKey(name)) {
                    return "Cost: " + vegetableTable.get(name) * price;
                }
                return "Vegetable not found.";

            default:
                return "Invalid task.";
        }
    }

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("VegetableService", new VegetableComputeEngine());
            System.out.println("RMI Server running on port 1099...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
