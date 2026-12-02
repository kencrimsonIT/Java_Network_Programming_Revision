package Test_2.Task_2;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Dao {
    private Connection connection;
    private Statement statement;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;

    public Dao() {
        String driver = "net.ucanaccess.jdbc.UcanaccessDriver";
        String url = "jdbc:ucanaccess://D:\\Network Programming\\Database\\banking.accdb";

        try {
            Class.forName(driver);
            connection = DriverManager.getConnection(url);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void closeConnection() {
        try {
            if (this.connection != null) this.connection.close();
            if (this.preparedStatement != null) this.preparedStatement.close();
            if (this.resultSet != null) this.resultSet.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean checkUsername(String username) {
        String query = "SELECT * FROM users WHERE username=?";
        try {
            this.preparedStatement = connection.prepareStatement(query);
            this.preparedStatement.setString(1, username);
            this.resultSet = this.preparedStatement.executeQuery();
            if (this.resultSet.next()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean checkLogin(String username, String password) {
        String query = "SELECT * FROM users WHERE username=?, password=?";
        try {
            this.preparedStatement = connection.prepareStatement(query);
            this.preparedStatement.setString(1, username);
            this.preparedStatement.setString(2, password);
            this.resultSet = this.preparedStatement.executeQuery();
            if (this.resultSet.next()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void deposit(int accountNumber, String param) {
        int amount = Integer.parseInt(param.trim());
        String query = "UPDATE users SET balance = balance + ? WHERE account_number=?";
        executeTransaction(query, accountNumber, amount, "GUI");
    }

    public void withdraw(int accountNumber, String param) {
        int amount = Integer.parseInt(param.trim());
        String query = "UPDATE users SET balance = balance - ? WHERE account_number=?";
        executeTransaction(query, accountNumber, amount, "RUT");
    }

    public void executeTransaction(String updateQuery, int accountNumber, int amount, String type) {
        String query = "INSERT INTO transactions (account_number, transaction_date, transaction_type, amount) VALUES (?, ?, ?, ?)";
        boolean isCommitted = false;
        try {
            this.connection.setAutoCommit(false);

            try (PreparedStatement update = connection.prepareStatement(updateQuery)) {
                update.setInt(1, amount);
                update.setInt(2, accountNumber);
                if (type.equalsIgnoreCase("RUT")) update.setInt(3, amount);
                update.executeUpdate();
            }

            try (PreparedStatement log = connection.prepareStatement(query)) {
                log.setInt(1, accountNumber);
                log.setDate(2, Date.valueOf(LocalDate.now()));
                log.setString(3, type);
                log.setInt(4, amount);
                log.executeUpdate();
            }

            connection.commit();
            isCommitted = true;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (!isCommitted) connection.rollback();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public int getBalance(int accountNumber) {
        String query = "SELECT balance FROM users WHERE account_number=?";
        try {
            this.preparedStatement = connection.prepareStatement(query);
            this.preparedStatement.setInt(1, accountNumber);
            this.resultSet = this.preparedStatement.executeQuery();
            if (this.resultSet.next()) {
                return this.resultSet.getInt("balance");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public List<Transaction> getTransactions(int accountNumber) {
        List<Transaction> transactions = new ArrayList<>();
        String query  = "SELECT * FROM transctions WHERE account_number=?";
        try {
            this.preparedStatement = this.connection.prepareStatement(query);
            this.preparedStatement.setInt(1, accountNumber);
            this.resultSet = this.preparedStatement.executeQuery();
            while (this.resultSet.next()) {
                Transaction transaction = new Transaction();
                transaction.setAccountNumber(this.resultSet.getInt("account_number"));
                LocalDate date = this.resultSet.getDate("transaction_date").toLocalDate();
                transaction.setAction(resultSet.getString("action"));
                transaction.setAmount(resultSet.getInt("amount"));
                transactions.add(transaction);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public int getAccountNumber(String username) {
        String query = "SELECT account_number FROM users WHERE username=?";
        try {
            this.preparedStatement = connection.prepareStatement(query);
            this.preparedStatement.setString(1, username);
            this.resultSet = this.preparedStatement.executeQuery();
            if (this.resultSet.next()) return this.resultSet.getInt("account_number");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
