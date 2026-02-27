package compute;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class VegetableComputeTaskRegistry {

    public static Object sendTask(Task task) {

        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            Compute compute =
                    (Compute) registry.lookup("VegetableService");

            return compute.executeTask(task);

        } catch (Exception e) {
            e.printStackTrace();
            return "RMI Error: " + e.getMessage();
        }
    }
}
