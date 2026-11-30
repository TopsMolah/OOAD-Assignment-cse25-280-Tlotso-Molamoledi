public class Main{
    public static void main(String[] args){
        DatabaseManager.init();
        System.out.println("Database Ready");
        
        IndividualCustomer c = new IndividualCustomer("C001","Tlotso","Molamoledi","Parakarungu","767474790");
        c.setProofOfEmployment("Employment letter-NASA");
        CompanyCustomer co= new CompanyCustomer("C002","Kalahari Traders","Francistown","765483939");

        c.openAccount("savings",1000);
        c.openAccount("investment",500);
        Account chq =c.openAccount("cheque",0,"NASA","Parakarungu" );
        co.openAccount("investment", 2000);

        
        chq.deposit(8000, "SALARY");

        for (Customer cust: new Customer []{c,co}){
            for (Account a :cust.getAccounts()) {
            if(a instanceof InterestBearing ib){
                ib.payInterest();
            }
                System.out.printf("%s %s %s:BWP %.2f%n", 
                cust.getDisplayName(),
                a.getAccountType(),
                a.getAccountNumber(),
                a.getBalance());
        }
    }

        try {
            co.openAccount("Cheque",0,"X","Y");
        }catch(IllegalStateException e){
        System.out.println("Blocked: "+ e.getMessage());
        }

        }

    }
