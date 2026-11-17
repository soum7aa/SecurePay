//We create a Transaction object because we want to represent the database record as a Java object.(object mapping-converting databse records into java objects)
//import libararies from util pacakge
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TransactionDAO {
    public Transaction getTransactionById(int transactionId){
        String sql="SELECT * FROM transactions WHERE transaction_id=?";
        try(Connection connection = DatabaseConnection.getConnection()){
            try(PreparedStatement statement = connection.prepareStatement(sql)){  //connection.prepareStatement(sql) sends your SQL structure to PostgreSQL for preparation.statement represents that prepared SQL statement.
                statement.setInt(1, transactionId);
                try(ResultSet result = statement.executeQuery()){
                    if(result.next()){
                        int id=result.getInt("transaction_id");
                        String sender=result.getString("sender");
                        String receiver = result.getString("receiver");
                        BigDecimal amount=result.getBigDecimal("amount");
                        String status=result.getString("status");

                        Transaction transaction=new Transaction(id,sender,receiver,amount,status);
                        return transaction;
                    }
                    return null;      //rs.next() returns false, so the if block is skipped. We need to return something in that situation.
                    

                }
            }


        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return null;  //if there is an exception, we return null because we cannot retrieve the transaction.

    }

    // Connect to PostgreSQL.
// Prepare the SQL query.
// Bind the transaction ID.
// Execute the query.
// Check whether a row exists.
// Extract its values.
// Construct and return a Transaction object.
// Handle the no-result and exception cases.

    public boolean saveTransaction(Transaction transaction){
        String sql="INSERT INTO transactions (transaction_id, sender, receiver, amount, status) VALUES (?,?,?,?,?)";
        try(Connection connection=DatabaseConnection.getConnection()){
            try(PreparedStatement statement=connection.prepareStatement(sql)){
                
                statement.setInt(1, transaction.getId());
                statement.setString(2, transaction.getSender());
                statement.setString(3, transaction.getReceiver());
                statement.setBigDecimal(4, transaction.getAmount());
                statement.setString(5, transaction.getStatus());

                int rowsInserted=statement.executeUpdate();
                return rowsInserted>0;  //returns true if the insert was successful (rowsInserted>0), false otherwise.

            }
    
        } catch(SQLException e){
            System.out.println("Error occurred while saving transaction."+ e.getMessage());
        }
        return false;  //if there is an exception, we return false because we cannot save the transaction.

    }

    public ArrayList<Transaction> getAllTransactions(){
        ArrayList<Transaction> transactions=new ArrayList<>();
        String sql="SELECT * FROM transactions";
        try(Connection connection=DatabaseConnection.getConnection()){
            try(PreparedStatement statement= connection.prepareStatement(sql)){
                try(ResultSet result=statement.executeQuery()){
                    while(result.next()){
                        int id=result.getInt("transaction_id");
                        String sender=result.getString("sender");
                        String receiver=result.getString("receiver");
                        BigDecimal amount=result.getBigDecimal("amount");
                        String status=result.getString("status").toUpperCase();

                        Transaction transaction=new Transaction(id,sender,receiver,amount,status);
                        transactions.add(transaction);

                    }
                    return transactions;  //return the list of transactions after processing all rows in the result set.
                }
            }



        
        } catch(SQLException e){
            e.printStackTrace();
        }
        return transactions;  //Remember, your method returns ArrayList<Transaction>. Java requires a return value even if a database exception occurs.
    }

    public boolean updateTransactionStatus(int transactionId, String newStatus){
        String sql="UPDATE transactions SET status=? WHERE transaction_id=?";
        try(Connection connection=DatabaseConnection.getConnection()){
            try(PreparedStatement statement=connection.prepareStatement(sql)){
                statement.setString(1, newStatus);
                statement.setInt(2, transactionId);

                int rowsUpdated=statement.executeUpdate();
                return rowsUpdated>0;  //returns true if the update was successful (rowsUpdated>0), false otherwise.

            }
        } catch(SQLException e){
            e.printStackTrace();
        }
        return false;  //if there is an exception, we return false because we cannot update the transaction.


    }

    public boolean deleteTransaction(int transactionId){
        String sql="DELETE FROM transactions WHERE transaction_id=?";
        try(Connection connection=DatabaseConnection.getConnection()){
            try(PreparedStatement statement=connection.prepareStatement(sql)){
                statement.setInt(1, transactionId);
                int rowsDeleted=statement.executeUpdate();
                return rowsDeleted>0;  //returns true if the delete was successful (rowsDeleted>0), false otherwise.

            }
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        }
      //if there is an exception, we return false because we cannot delete
    }
}


