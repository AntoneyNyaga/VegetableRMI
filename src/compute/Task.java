package compute;

import java.io.Serializable;
import java.rmi.RemoteException;

public interface Task extends Serializable {

    Object execute() throws RemoteException;

}
