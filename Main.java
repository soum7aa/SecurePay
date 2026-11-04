public class Main {
    public static void main(String[] args) {
        Transactions t1=new Transactions(1001,
            "NAREN", "SOUMYA", 50, "PENDING");

            System.out.println("TransactionId:"+t1.getid());
             System.out.println("Sender:"+t1.getsender());
              System.out.println("Reciever"+t1.getreceiver());
               System.out.println("Amount:"+t1.getamount());
               System.out.println("Status:"+t1.getstatus());
               t1.completeTransaction();
                System.out.println("updated Status:"+t1.getstatus());


    }
}

