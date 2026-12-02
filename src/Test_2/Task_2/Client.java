package Test_2.Task_2;

import java.io.IOException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Client {
    private static final int PORT = 1099;

    static void main(String[] args) {
        try {
            new BankingProcess().run();
        } catch (IOException | NotBoundException e) {
            e.printStackTrace();
        }
    }
}
