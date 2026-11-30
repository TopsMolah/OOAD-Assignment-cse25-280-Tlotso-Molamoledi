public class SampleData {
    public static void load() {
        CustomerDAO dao = new CustomerDAO();
        if (dao.findById("C001") != null) return;

        IndividualCustomer c = new IndividualCustomer(
                "C001", "Tlotso", "Molamoledi", "Parakarungu", "767474790");
        c.setPassword("pass123");
        c.setProofOfEmployment("Employment letter-NASA");
        c.openAccount("savings", 1000);
        c.openAccount("investment", 500);
        save(c);

        CompanyCustomer co = new CompanyCustomer(
                "C002", "Kalahari Traders", "Francistown", "767474791");
        co.setPassword("pass123");
        co.openAccount("investment", 2000);
        save(co);
    }

    static void save(Customer c) {
        new CustomerDAO().save(c);
        for (Account a : c.getAccounts()) {
            new AccountDAO().save(c.getCustomerId(), a);
            for (Transaction t : a.getTransactions())
                new TransactionDAO().save(a.getAccountNumber(), t);
        }
    }
}