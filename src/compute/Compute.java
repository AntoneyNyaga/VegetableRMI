package compute;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Compute extends Remote {
    String executeTask(String taskType, String name, double price) throws RemoteException;
}
