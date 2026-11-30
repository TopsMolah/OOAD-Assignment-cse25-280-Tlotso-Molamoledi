public class DaoTest {
    static void persist(Customer c) {
        new CustomerDAO().save(c);
        for (Account a : c.getAccounts()) {
            new AccountDAO().save(c.getCustomerId(), a);
            for (Transaction t : a.getTransactions())
                new TransactionDAO().save(a.getAccountNumber(), t);
        }
    }

    public static void main(String[] args) {
        DatabaseManager.init();
        new CustomerDAO().delete("C001");

        IndividualCustomer c = new IndividualCustomer(
                "C001", "Tlotso", "Molamoledi", "Parakarungu", "767474790");
        c.setPassword("pass123");
        c.openAccount("savings", 1000);
        c.openAccount("investment", 500);
        persist(c);
        System.out.println("Created: " + c.getDisplayName());

        Customer r = new CustomerDAO().findById("C001");
        System.out.println("Read back: " + r.getDisplayName()
                + ", password ok: " + r.checkPassword("pass123"));
        for (Account a : r.getAccounts())
            System.out.printf("  %s %s BWP %.2f (%d transactions)%n",
                    a.getAccountType(), a.getAccountNumber(),
                    a.getBalance(), a.getTransactions().size());

        Account s = r.getAccounts().get(0);
        s.deposit(250);
        new AccountDAO().updateBalance(s);
        new TransactionDAO().save(s.getAccountNumber(),
                s.getTransactions().get(s.getTransactions().size() - 1));
        Account s2 = new CustomerDAO().findById("C001").getAccounts().get(0);
        System.out.printf("After deposit: BWP %.2f%n", s2.getBalance());

        new CustomerDAO().delete("C001");
        System.out.println("After delete: " + new CustomerDAO().findById("C001"));
    }
}