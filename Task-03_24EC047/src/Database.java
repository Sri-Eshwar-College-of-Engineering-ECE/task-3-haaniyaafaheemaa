import java.util.HashMap;

public class Database {

    private HashMap<String, Integer> data = new HashMap<>();

    public Database() {
        data.put("A", 1000);
        data.put("B", 500);
    }

    public synchronized void update(String key, int value) {
        data.put(key, value);
    }

    public synchronized int read(String key) {
        return data.getOrDefault(key, 0);
    }

    public void display() {
        System.out.println(data);
    }
}