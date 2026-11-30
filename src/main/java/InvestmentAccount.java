public class InvestmentAccount extends Account implements Withdrawable, InterestBearing{
    private static final double RATE = 0.05;
    public static final double MIN_OPENING  =500.00;
    
    public InvestmentAccount(double initialDeposit){
        if (initialDeposit < MIN_OPENING)
            throw new IllegalArgumentException("Investment account needs an opening deposit of at least BWP" + MIN_OPENING);
        deposit(initialDeposit,"OPENING DEPOSIT");
    }

    @Override public double calculateInterest(){return balance * RATE; }

    @Override public void payInterest(){
        double interest = calculateInterest();
        if (interest > 0) deposit(interest,"INTEREST");
    }

    @Override public boolean withdraw(double amount){ return doWithdraw(amount); }
    @Override public String getAccountType(){return "Investment"; }
 
                InvestmentAccount(){}
}