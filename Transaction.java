import java.util.*;
import java.sql.Timestamp;
public class Main
{
    static void checkBalance(BankAccount bank, double amount) throws InsufficientBalanceException{
        if(bank.getBalance()<amount){
            throw new InsufficientBalanceException("Insufficent Balance, cannot complete transaction");
        }
    }
    public static Transaction transferFunds(BankAccount from, BankAccount to, double amount, String code){
        try{
            checkBalance(from, amount);
        }
        catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
            return null;
        }
        double deduct = from.getBalance()-amount;
        double addto = to.getBalance()+amount;
        from.putAmount(deduct);
        to.putAmount(addto);
        Date d = new Date();
        Timestamp ts = new Timestamp(d.getTime());
        Transaction t = new Transaction(code, ts.toString(), amount);
        return t;
    }
public static void main(String[] args) {
Scanner in = new Scanner(System.in);
String fromName, toName, fromNumber, toNumber, code;
double fromBalance, toBalance, amount;
System.out.println("Account 1:");
System.out.print("Account Number:");
fromNumber = in.nextLine();
System.out.print("Account Name:");
fromName = in.nextLine();
System.out.print("Balance:");
fromBalance = in.nextDouble();
in.nextLine();
BankAccount b1 = new BankAccount(fromNumber, fromName, fromBalance);
System.out.println("Account 2:");
System.out.print("Account Number:");
toNumber = in.nextLine();
System.out.print("Account Name:");
toName = in.nextLine();
System.out.print("Balance:");
toBalance = in.nextDouble();
in.nextLine();
BankAccount b2 = new BankAccount(toNumber, toName ,toBalance);
System.out.println("Transfer Details:");
System.out.print("Amount:");
amount = in.nextDouble();
in.nextLine();
System.out.print("Transaction code:");
code = in.nextLine();
Transaction tx = transferFunds(b1, b2, amount, code);
        if (tx != null) {
            System.out.println("Transaction Successful!");
            System.out.println("Code: " + tx.getCode());
            System.out.println("Timestamp: " + tx.getTimestamp());
            System.out.println("Amount: " + tx.getAmount());
            System.out.println("Updated balance (From): " + b1.getBalance());
            System.out.println("Updated balance (To): " + b2.getBalance());
        }
}
}
class Transaction{
    private String code, timestamp;
    private double amount;
    public Transaction(String code, String timestamp, double amount){
        this.code = code;
        this.timestamp = timestamp;
        this.amount = amount;
    }
    public String getCode(){
        return code;
    }
    public String getTimestamp(){
        return timestamp;
    }
    public double getAmount(){
        return amount;
    }
}
class BankAccount{
    private String accNo, accName;
    private double balance;
    public BankAccount(String accNo, String accName, double balance){
        this.accNo = accNo;
        this.accName = accName;
        this.balance = balance;
    }
    public String getAccNo(){
        return accNo;
    }
    public String getAccName(){
        return accName;
    }
    public double getBalance(){
        return balance;
    }
    public void putAmount(double balance){
        this.balance = balance;
    }
}
class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String message){
        super(message);
    }
}
