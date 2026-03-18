public class TransactionManager {

    private boolean active = false;

    public void begin() {
        active = true;
        System.out.println("Transaction Started");
    }

    public void commit() {
        if(active) {
            System.out.println("Transaction Committed");
            active = false;
        }
    }

    public void rollback() {
        if(active) {
            System.out.println("Transaction Rolled Back");
            active = false;
        }
    }
}