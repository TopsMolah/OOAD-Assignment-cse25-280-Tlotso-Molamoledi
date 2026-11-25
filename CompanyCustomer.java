
public class CompanyCustomer extends Customer{
    private final String companyName;
    private String registrationNumber;
    private String contactPerson;

    public CompanyCustomer(String customerId, String companyName, String address, String contactNumber){
        super(customerId, address, contactNumber);
        this.companyName= companyName;
    }
    @Override public String getDisplayName(){return companyName; }
    @Override protected boolean canOpenChequeAccount(){return false; }

    public String getCompanyName(){return companyName; }
    public String getRegistrationNumber(){return registrationNumber;}
    public void setRegistrationNumber(String r){this.registrationNumber=r; }
    public String getContactPerson(){return contactPerson;}
    public void setContactPerson(String c){this.contactPerson=c;}

}