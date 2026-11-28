import java.util.*;

public class CustomerDAO {
    private static final Map<String, Customer> store = new LinkedHashMap<>();

    public void save (Customer c){ store.put(c.getCustomerId(), c); }
    public Customer findById(String id) {return store.get(id);}
}
