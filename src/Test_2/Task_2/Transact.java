package Test_2.Task_2;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Transact extends Remote {
    boolean checkUsername(String username) throws RemoteException;
    boolean checkLogin(String username, String password) throws RemoteException;
    void deposit(int accountNumber, String param) throws RemoteException;
    void withdraw(int accountNumber, String param) throws RemoteException;
    int getBalance(int accountNumber) throws RemoteException;
    List<Transaction> getTransactions(int accountNumber) throws RemoteException;
    int getAccountNumber(String username) throws RemoteException;
}
