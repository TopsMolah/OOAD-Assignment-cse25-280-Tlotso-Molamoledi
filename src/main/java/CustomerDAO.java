import java.sql.*;
import java.util.*;

public class CustomerDAO {

    public void save(Customer c) {
        String type = "Individual";
        String first = null, sur = null, company = null, gender = null, income = null;
        String kin = null, kinRel = null, proof = null, reg = null, person = null;
        java.sql.Date dob = null;

        if (c instanceof IndividualCustomer i) {
            first = i.getFirstName();
            sur = i.getSurname();
            gender = i.getGender();
            income = i.getSourceOfIncome();
            kin = i.getNextOfKin();
            kinRel = i.getNextOfKinRelationship();
            proof = i.getProofOfEmployment();
            if (i.getDateOfBirth() != null) dob = java.sql.Date.valueOf(i.getDateOfBirth());
        } else if (c instanceof CompanyCustomer co) {
            type = "Company";
            company = co.getCompanyName();
            reg = co.getRegistrationNumber();
            person = co.getContactPerson();
        }

        String sql = "MERGE INTO customers (customer_id, customer_type, first_name, surname, "
                + "company_name, address, contact_number, password_hash, gender, source_of_income, "
                + "next_of_kin, next_of_kin_relationship, proof_of_employment, date_of_birth, "
                + "registration_number, contact_person) KEY (customer_id) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getCustomerId());
            ps.setString(2, type);
            ps.setString(3, first);
            ps.setString(4, sur);
            ps.setString(5, company);
            ps.setString(6, c.getAddress());
            ps.setString(7, c.getContactNumber());
            ps.setString(8, c.getPasswordHash());
            ps.setString(9, gender);
            ps.setString(10, income);
            ps.setString(11, kin);
            ps.setString(12, kinRel);
            ps.setString(13, proof);
            ps.setDate(14, dob);
            ps.setString(15, reg);
            ps.setString(16, person);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not save customer", e);
        }
    }

    public Customer findById(String id) {
        String sql = "SELECT * FROM customers WHERE customer_id = ?";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return null;

            Customer c;
            if ("Company".equals(rs.getString("customer_type"))) {
                CompanyCustomer co = new CompanyCustomer(id, rs.getString("company_name"),
                        rs.getString("address"), rs.getString("contact_number"));
                co.setRegistrationNumber(rs.getString("registration_number"));
                co.setContactPerson(rs.getString("contact_person"));
                c = co;
            } else {
                IndividualCustomer ic = new IndividualCustomer(id, rs.getString("first_name"),
                        rs.getString("surname"), rs.getString("address"),
                        rs.getString("contact_number"));
                ic.setGender(rs.getString("gender"));
                ic.setSourceOfIncome(rs.getString("source_of_income"));
                ic.setNextOfKin(rs.getString("next_of_kin"));
                ic.setNextOfKinRelationship(rs.getString("next_of_kin_relationship"));
                ic.setProofOfEmployment(rs.getString("proof_of_employment"));
                java.sql.Date d = rs.getDate("date_of_birth");
                if (d != null) ic.setDateOfBirth(d.toLocalDate());
                c = ic;
            }
            c.setPasswordHash(rs.getString("password_hash"));
            for (Account a : new AccountDAO().findByCustomer(id)) c.addLoadedAccount(a);
            return c;
        } catch (SQLException e) {
            throw new RuntimeException("Could not read customer", e);
        }
    }

    public void delete(String id) {
        AccountDAO accounts = new AccountDAO();
        for (Account a : accounts.findByCustomer(id)) accounts.delete(a.getAccountNumber());
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "DELETE FROM customers WHERE customer_id = ?")) {
            ps.setString(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not delete customer", e);
        }
    }
}