import java.util.ArrayList;

public class LogManager {

    private ArrayList<String> logs = new ArrayList<>();

    public void log(String message) {
        logs.add(message);
        System.out.println("LOG: " + message);
    }

    public void showLogs() {
        System.out.println("Transaction Logs:");
        for(String log : logs) {
            System.out.println(log);
        }
    }
}