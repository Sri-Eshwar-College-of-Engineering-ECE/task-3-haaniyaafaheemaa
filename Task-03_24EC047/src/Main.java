import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Database db = new Database();
        TransactionManager tm = new TransactionManager();
        LogManager log = new LogManager();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter amount to transfer from A to B:");
        int transferAmount = sc.nextInt();

        // Start Transaction
        tm.begin();

        int balanceA = db.read("A");
        int balanceB = db.read("B");

        if(balanceA >= transferAmount) {

            db.update("A", balanceA - transferAmount);
            db.update("B", balanceB + transferAmount);

            log.log("Transferred " + transferAmount + " from A to B");

            tm.commit();

        } else {

            log.log("Transaction failed due to insufficient balance");
            tm.rollback();
        }

        db.display();
        log.showLogs();
        sc.close();
    }
}