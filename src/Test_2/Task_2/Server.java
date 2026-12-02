package Test_2.Task_2;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    private static final int PORT = 1099;

    public static void main(String[] args) {
//        try {
//            Registry registry = LocateRegistry.createRegistry(PORT);
//            registry.rebind("Transact", new TransactImpl());
//        } catch (IOException e) {
//            e.printStackTrace();
//        }

        /*try {
            Registry registry = LocateRegistry.createRegistry(PORT);
            registry.rebind("Transact", new TransactImpl());
        } catch (IOException e) {
            e.printStackTrace();
        }*/

        try {
            Registry registry = LocateRegistry.createRegistry(PORT);
            registry.rebind("Transact", new TransactImpl());
            System.out.println("Server started!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
