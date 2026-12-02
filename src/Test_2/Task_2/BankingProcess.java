package Test_2.Task_2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.rmi.NotBoundException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.StringTokenizer;

public class BankingProcess {
    private static final int PORT = 1099;

    private Registry registry;
    private BufferedReader userIn;
    private PrintWriter userOut;
    private Transact transactDao;

    public BankingProcess() throws IOException, NotBoundException {
        registry = LocateRegistry.getRegistry("localhost", PORT);
        this.transactDao = (Transact) registry.lookup("Transact");
        this.userIn = new BufferedReader(new InputStreamReader(System.in));
        this.userOut = new PrintWriter(System.out, true);
    }

    public void run() {
        sendResponse(userOut, "Welcome to NLU e-Bank...");
        String command, syntax, param;
        String username = null;
        int accountNumber = 0;
        boolean isLoggedIn = false;
        boolean isQuit = false;
        StringTokenizer st;

        //Before login
        while (!isLoggedIn && !isQuit) {
            try {
                this.userOut.print(">");
                this.userOut.flush();
                command = this.userIn.readLine();
                if (command.isBlank()) {
                    sendResponse(userOut, "Please enter your command.");
                    continue;
                }
                st = new StringTokenizer(command);
                syntax = st.nextToken();
                param = command.substring(syntax.length()).trim();

                switch (syntax.toUpperCase()) {
                    case "QUIT":
                        sendResponse(userOut, "Quitting...");
                        isQuit = true;
                        break;

                    case "USER":
                        if (this.transactDao.checkUsername(param)) {
                            username = param;
                            sendResponse(userOut, "Logged in as " + username);
                        } else {
                            sendResponse(userOut, "Unknown username.");
                        }
                        break;

                    case "PASSWORD":
                        if (username == null) {
                            sendResponse(userOut, "Please enter your username.");
                            continue;
                        } else if (this.transactDao.checkLogin(username, param)) {
                            accountNumber = transactDao.getAccountNumber(username);
                            isLoggedIn = true;
                            sendResponse(userOut, "Logged in successfully.");
                        } else {
                            sendResponse(userOut, "Logged in failure.");
                        }
                        break;

                    default:
                        sendResponse(userOut, "Unknown syntax.");
                        break;
                }
            } catch (IOException e) {
                isQuit = true;
                e.printStackTrace();
            }
        }


        // After logged in
        while (isLoggedIn && !isQuit) {
            try {
                this.userOut.print(">");
                this.userOut.flush();
                command = this.userIn.readLine();
                if (command.isBlank()) {
                    sendResponse(userOut, "Please enter your command.");
                    continue;
                }
                st = new StringTokenizer(command);
                syntax = st.nextToken();
                param = command.substring(syntax.length()).trim();

                switch (syntax.toUpperCase()) {
                    case "QUIT":
                        sendResponse(userOut, "Quitting...");
                        isQuit = true;
                        break;

                    case "DEPOSIT":
                        this.transactDao.deposit(accountNumber, param);
                        break;

                    case "WITHDRAW":
                        this.transactDao.withdraw(accountNumber, param);
                        break;

                    case "BALANCE":
                        displayBalance(this.transactDao.getBalance(accountNumber));
                        break;

                    case "REPORT":
                        displayTransactionHistory(this.transactDao.getTransactions(accountNumber));
                        break;

                    default:
                        sendResponse(userOut, "Unknown syntax.");
                        break;
                }
            } catch (IOException e) {
                isQuit = true;
                e.printStackTrace();
            }
        }
    }

    private void displayTransactionHistory(List<Transaction> transactions) {
        if (transactions == null || transactions.isEmpty()) {
            sendResponse(userOut, "No transactions found.");
            return;
        }

        for (Transaction transaction : transactions) {
            sendResponse(userOut, transaction.toString());
        }
    }

    private void sendResponse(PrintWriter pw, String message) {
        pw.println(message);
        pw.flush();
    }

    private void displayBalance(int balance) {
        sendResponse(userOut, "Balance: " + balance);
    }
}
