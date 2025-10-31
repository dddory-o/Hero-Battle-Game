package observer;

public class Announcer implements Observer {
    public void update(String msg) {
        System.out.println("📢 " + msg);
    }
}
