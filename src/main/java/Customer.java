import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Customer{
    private final String customerId;
    private String address;
    public String contactNumber;
    private final List<Account> accounts= new ArrayList<>();


    protected Customer(String customerId, String address,String contactNumber){
        this.customerId= customerId;
        this.address= address;
        this.contactNumber =contactNumber;
    }
    
    public abstract String getDisplayName();
    protected abstract boolean canOpenChequeAccount();

    public Account openAccount(String type, double initialDeposit,String... details)
    { Account acc = switch(type.toLowerCase()){
            case "savings"->  new SavingsAccount();
            case "investment"-> new InvestmentAccount(initialDeposit);
            case "cheque"->{
                if ( !canOpenChequeAccount())
                    throw new IllegalStateException("The Cheque account is for the working class");
                if (details.length<2)
                     throw new IllegalArgumentException("Employer name and address are required");
                yield new ChequeAccount(details[0], details[1]);
             }
             default-> throw new IllegalArgumentException("Unknown account type:"+ type);
        };
        if (initialDeposit > 0 && !( acc instanceof  InvestmentAccount))
             acc.deposit(initialDeposit, "OPENING DEPOSIT");
        accounts.add(acc);
        return acc;

        }
        public List<Account>getAccounts() {return Collections.unmodifiableList(accounts);}
        public String getCustomerId(){ return customerId;}
        public String getAddress(){return address;}
        public void setAddress(String address){this.address=address;}
        public String getContactNumber(){return contactNumber;}
        public void setContactNumber(String contactNumber){this.contactNumber=contactNumber;}

        private String passwordHash;
        public void setPassword(String password){
            this.passwordHash = hash(password);
        }

        public boolean checkPassword(String password) {
            return passwordHash != null && passwordHash.equals(hash(password));
        }

        private static String hash(String s) {
            try {
                byte[] d = MessageDigest.getInstance("SHA-256")
                        .digest(s.getBytes(StandardCharsets.UTF_8));
                 StringBuilder sb = new StringBuilder();
                 for (byte b : d) sb.append(String.format("%02x", b));
                 return sb.toString();    

            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }



public String getPasswordHash() { return passwordHash; }
void setPasswordHash(String h) { this.passwordHash = h; }
void addLoadedAccount(Account a) { accounts.add(a); }}