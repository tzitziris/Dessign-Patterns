import _1_singleton_pettern.Singleton;

public class Main {
    public static void main(String[] args) {
        Singleton s = Singleton.getInstance("something");
        System.out.println(s);
    }
}