
import java.time.LocalDate;

public class IndividualCustomer extends Customer{
    private final String firstName;
    private final String surname;
    private String gender, sourceOfIncome, nextOfKin, nextOfKinRelationship, proofOfEmployment;
    private LocalDate dateOfBirth;

    public IndividualCustomer(String customerId,String firstName,String surname, String address,String contactNumber){
        super(customerId, address, contactNumber);
        this.firstName = firstName;
        this.surname = surname;
    }
  @Override public String getDisplayName(){return firstName + "" + surname; }  
  @Override protected boolean canOpenChequeAccount(){
     return proofOfEmployment != null && !proofOfEmployment.isBlank();
    
  }
  public String getFirstName(){return firstName;}
  public String getSurname() {return surname;}
  public String getGender(){return gender;}
  public void setGender(String gender){this.gender=gender;}
  public String getSourceOfIncome(){return sourceOfIncome;}
  public void setSourceOfIncome(String sourceOfIncome){this.sourceOfIncome=sourceOfIncome;}
  public String getNextOfKin(){return nextOfKin;}
  public void setNextOfKin(String nextOfKin){this.nextOfKin=nextOfKin;}
  public String getNextOfKinRelationship(){return nextOfKinRelationship;}
  public void setNextOfKinRelationship(String r){this.nextOfKinRelationship = r;}
  public String getProofOfEmployment(){return proofOfEmployment;}
  public void setProofOfEmployment(String p){this.proofOfEmployment=p;}
  public LocalDate getDateOfBirth(){return dateOfBirth;}
  public void setDateOfBirth(LocalDate d){this.dateOfBirth=d;}
}
