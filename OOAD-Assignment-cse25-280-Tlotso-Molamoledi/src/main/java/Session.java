public class Session {
    private static Customer current;

    public static Customer getCustomer(){return current;}
    public static void setCustomer(Customer c){ current = c;}
    public static void clear(){ current = null;}
    
}
