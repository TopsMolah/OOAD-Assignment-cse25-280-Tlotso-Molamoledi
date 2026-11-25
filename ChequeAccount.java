
public class ChequeAccount extends Account implements Withdrawable {
    private final String employerName;
    private final String employerAddress;

    public ChequeAccount(String employerName, String employerAddress){
        if (employerName == null ||employerName.isBlank() || employerAddress == null || employerAddress.isBlank())
            throw new IllegalArgumentException("Cheque account require employer name and address");
        this.employerName = employerName;
        this.employerAddress = employerAddress;
    }

    public String getEmployerName(){return employerName; }
    public String getEmployerAddress(){return employerAddress;}

    @Override public boolean withdraw(double amount){ return doWithdraw(amount);}
    @Override public String getAccountType(){ return "Cheque";}
}