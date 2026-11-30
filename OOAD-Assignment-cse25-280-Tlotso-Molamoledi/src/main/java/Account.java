import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public abstract class Account {
    private static int counter = 1000;
    private String accountNumber;
    protected double balance;
    private final List<Transaction> transactions= new ArrayList<>(); 

    void restore(String number, double bal) {
        this.accountNumber = number;
        this.balance = bal;
        int n = Integer.parseInt(number.substring(3));
        if (n > counter) counter = n;
    }

    protected Account(){
        this .accountNumber = "ACC" + (++counter);
    }

    public void deposit(double amount){
        deposit(amount,"DEPOSIT");
    }

    public void deposit(double amount,String note) {
        if(amount<=0)throw new IllegalArgumentException("Deposit must be greater than zero");
        balance += amount;
        transactions.add(new Transaction(note,amount));
    }
    protected boolean doWithdraw(double amount){
        if (amount<= 0|| amount>balance) return false; 
        balance-=amount;
        transactions.add(new Transaction("WITHDRAWAL", amount));
        return true;
    }

    public double getBalance(){return balance;}
    public String getAccountNumber(){return accountNumber;}
    public List<Transaction> getTransactions() {return Collections.unmodifiableList(transactions);}
    
    public abstract String getAccountType();

}
