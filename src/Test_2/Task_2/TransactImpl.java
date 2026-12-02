package Test_2.Task_2;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

public class TransactImpl extends UnicastRemoteObject implements Transact {
    protected TransactImpl() throws RemoteException {
        super();
    }

    @Override
    public boolean checkUsername(String username) {
        return new Dao().checkUsername(username);
    }

    @Override
    public boolean checkLogin(String username, String password) {
        return new Dao().checkLogin(username, password);
    }

    @Override
    public void deposit(int accountNumber, String param) {
        new Dao().deposit(accountNumber, param);
    }

    @Override
    public void withdraw(int accountNumber, String param) {
        new Dao().withdraw(accountNumber, param);
    }

    @Override
    public int getBalance(int accountNumber) {
        return new Dao().getBalance(accountNumber);
    }

    @Override
    public List<Transaction> getTransactions(int accountNumber) {
        return new Dao().getTransactions(accountNumber);
    }

    @Override
    public int getAccountNumber(String username) throws RemoteException {
        return new Dao().getAccountNumber(username);
    }
}
