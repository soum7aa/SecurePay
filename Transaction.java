import java.math.BigDecimal;
public class Transaction{
    private int transactionId;
    private String sender;
    private String receiver;
    private BigDecimal amount;
    private String status;

    public static final String PENDING="PENDING";
    public static final String COMPLETED="COMPLETED";
    public static final String FAILED="FAILED";

public Transaction(int id, String sender,String receiver, BigDecimal amount, String status){
    this.transactionId=id;
    this.sender=sender;
    this.receiver=receiver;
     
    this.amount=amount;
    this.status=status;

    if(!PENDING.equals(status)&&!COMPLETED.equals(status)&&!FAILED.equals(status)){    //Your constructor validates the status when an object is created. The setter validates it when someone changes the status later.
        throw new IllegalArgumentException("Invalid transaction status");
    }
}


public int getId(){
    return transactionId;
}
public void setId(int transactionId){
    this.transactionId=transactionId;
}

public String getSender(){
    return sender;
}
public void setSender(String sender){
    this.sender=sender;
}
public String getReceiver(){
    return receiver;
}
public void setReceiver(String receiver){
    this.receiver=receiver;
}
public BigDecimal getAmount(){
    return amount;
}
public void setAmount(BigDecimal amount){
    if(amount.compareTo(BigDecimal.ZERO) <= 0){
        throw new IllegalArgumentException("amount must be positive");
    }
    this.amount=amount;
}

public String getStatus(){
    return status;
}
public void setStatus(String status){
    if(!PENDING.equals(status)&&!COMPLETED.equals(status)&&!FAILED.equals(status)){
        throw new IllegalArgumentException("Invalid transaction status");
        }
    this.status=status;
    }
}