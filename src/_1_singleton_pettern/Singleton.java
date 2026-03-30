package _1_singleton_pettern;

public class Singleton {

    // 🔹 Static instance της κλάσης
    // Χρησιμοποιούμε 'volatile' για να είναι thread-safe
    private static volatile Singleton instance;

    // 🔹 Κάποιο δεδομένο που κρατάει το Singleton
    private String data;

    // 🔹 Private constructor
    // Δεν μπορεί κανείς να φτιάξει instance απευθείας με 'new'
    private Singleton(String data) {
        this.data = data;
    }

    // 🔹 Public method για να πάρεις το μοναδικό instance
    public static Singleton getInstance(String data) {
        // 🔹 Τοπική μεταβλητή για performance
        Singleton result = instance;

        // 🔹 Πρώτος έλεγχος για null χωρίς lock (γρήγορη διαδρομή)
        if (result == null) {
            // 🔹 synchronized block για thread safety
            synchronized (Singleton.class) {
                // 🔹 Ξανα-έλεγχος μέσα στο lock
                result = instance;
                if (result == null) {
                    // 🔹 Δημιουργούμε το μοναδικό instance
                    instance = result = new Singleton(data);
                }
            }
        }

        // 🔹 Επιστρέφει πάντα το ίδιο instance
        return result;
    }
}
/**
 *
*/