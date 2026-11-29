package Test_2.Task_2;

import java.io.IOException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    private static final int PORT = 1099;

    static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(PORT);
            registry.rebind("Transact", new TransactImpl());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
