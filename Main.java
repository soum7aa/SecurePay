import java.math.BigDecimal;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        TransactionDAO transactionDAO = new TransactionDAO();

        

        Transaction newTransaction=new Transaction(105,"soumya","Naren",new BigDecimal("2500"),Transaction.PENDING);
            try {
                newTransaction.setStatus("PROCESSING");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
            System.out.println("Current status:"+newTransaction.getStatus());
        boolean isSaved=transactionDAO.saveTransaction(newTransaction);
        if(isSaved){
            System.out.println("Transaction saved successfully.");
            } else {
            System.out.println("Failed to save transaction.");
            }
        


        Transaction transaction = transactionDAO.getTransactionById(104);
        if (transaction != null) {         //Checking for null prevents a NullPointerException when we try to access the transaction's properties.
            System.out.println("Transaction ID: " + transaction.getId());
            System.out.println("Sender: " + transaction.getSender());
            System.out.println("Receiver: " + transaction.getReceiver());
            System.out.println("Amount: " + transaction.getAmount());
            System.out.println("Status: " + transaction.getStatus());
        } else {
            System.out.println("Transaction not found.");
        }

    
    
        boolean isUpdated=transactionDAO.updateTransactionStatus(104,Transaction.COMPLETED);
        if(isUpdated){
            System.out.println("Transaction status updated successfully.");
        } else {
            System.out.println("Failed to update transaction status");
        }


        // boolean isDeleted = transactionDAO.deleteTransaction(102);
        // if (isDeleted) {
        //     System.out.println("Transaction deleted successfully.");
        // } else {
        //     System.out.println("Failed to delete transaction");
        // }



        ArrayList<Transaction> allTransactions=transactionDAO.getAllTransactions();
        for(Transaction ts:allTransactions){   //a temporary reference to the current object.
            System.out.println("Transaction ID: " + ts.getId());
            System.out.println("Sender: " + ts.getSender());
            System.out.println("Receiver: " + ts.getReceiver());
            System.out.println("Amount: " + ts.getAmount());
            System.out.println("Status: " + ts.getStatus());
            System.out.println("---------------------------");

        }

    }
}

        