public class SampleData {
    public static void load() {
        CustomerDAO dao = new CustomerDAO();
        if (dao.findById("C001") != null) return;

        person("C001", "Tlotso", "Molamoledi", "Parakarungu", "767474790", "Employment letter-NASA", 1000, 500);
        person("C002", "Kagiso", "Sebina", "Gaborone", "767474791", "Employment letter-BTC", 2500, 800);
        person("C003", "Neo", "Kgosi", "Francistown", "767474792", "Employment letter-Debswana", 1800, 1200);
        person("C004", "Thato", "Mokgosi", "Maun", "767474793", "Employment letter-Air Botswana", 900, 600);
        person("C005", "Lesedi", "Ramotswe", "Mahalapye", "767474794", "Employment letter-BPC", 3200, 1500);
        person("C006", "Boitumelo", "Seretse", "Serowe", "767474795", "Employment letter-Sechaba", 1500, 600);
        person("C007", "Mpho", "Motsumi", "Molepolole", "767474796", "Employment letter-FNB", 2100, 950);

        company("C008", "Kalahari Traders", "Francistown", "767474797", 5000);
        company("C009", "Okavango Supplies", "Maun", "767474798", 7500);
        company("C010", "Tswana Logistics", "Lobatse", "767474799", 12000);
    }

    static void person(String id, String first, String last, String addr,
                       String phone, String proof, double savings, double invest) {
        IndividualCustomer c = new IndividualCustomer(id, first, last, addr, phone);
        c.setPassword(phone);
        c.setProofOfEmployment(proof);
        c.openAccount("savings", savings);
        c.openAccount("investment", invest);
        save(c);
    }

    static void company(String id, String name, String addr, String phone, double invest) {
        CompanyCustomer co = new CompanyCustomer(id, name, addr, phone);
        co.setPassword(phone);
        co.openAccount("investment", invest);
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