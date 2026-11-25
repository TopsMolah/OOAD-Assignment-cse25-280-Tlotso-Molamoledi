
public class SavingsAccount extends Account implements InterestBearing{
    private static final double RATE = 0.0005;

    @Override public double calculateInterest(){return balance * RATE;}

    @Override public void payInterest(){
        double interest = calculateInterest();
        if( interest > 0) deposit(interest,"INTEREST");
    }
    @Override public String getAccountType(){return"Savings";}
    
}