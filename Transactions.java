public class Transactions{
    private int transactionId;
    private String sender;
    private String receiver;
    private double amount;
    private String status;

public Transactions(int id, String sender,String receiver, double amount, String status){
    this.transactionId=id;
    this.sender=sender;
    this.receiver=receiver;
     if (amount<=0){
        throw new IllegalArgumentException("amount must be positive");
    }
    this.amount=amount;
    this.status=status;
}


public int getid(){
    return transactionId;
}
public void setid(int TransactionId){
    this.transactionId=TransactionId;
}

public String getsender(){
    return sender;
}
public void setSender(String sender){
    this.sender=sender;
}
public String getreceiver(){
    return receiver;
}
public void setreciever(String receiver){
    this.receiver=receiver;
}
public double getamount(){
    return amount;
}
public void setAmount(double amount){
    
    this.amount=amount;
}

public String getstatus(){
    return status;
}

}

