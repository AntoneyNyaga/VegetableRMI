package compute;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.HashMap;

public class VegetableComputeEngine extends UnicastRemoteObject implements Compute {

    // Shared vegetable table
    public static HashMap<String, Double> vegetableTable = new HashMap<>();

    protected VegetableComputeEngine() throws RemoteException {
        super();
    }

    // ✅ Correct method matching Compute interface
    @Override
    public Object executeTask(Task task) throws RemoteException {
        return task.execute();
    }

    // Start RMI Server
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
