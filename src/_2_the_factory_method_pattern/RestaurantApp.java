package _2_the_factory_method_pattern;

// 1. Product
interface Order {
    void process();
    double getTotalWithFees(double subtotal);
}

// 2. Concrete Products
class DeliveryOrder implements Order {
    @Override
    public void process() {
        System.out.println("Preparing for delivery. Assigning driver...");
    }

    @Override
    public double getTotalWithFees(double subtotal) {
        return subtotal + 3.50; // delivery fee
    }
}

class TakeawayOrder implements Order {
    @Override
    public void process() {
        System.out.println("Preparing for takeaway. Ready at counter.");
    }

    @Override
    public double getTotalWithFees(double subtotal) {
        return subtotal; // no extra fee
    }
}

class DineInOrder implements Order {
    @Override
    public void process() {
        System.out.println("Preparing for dine-in. Assigning table...");
    }

    @Override
    public double getTotalWithFees(double subtotal) {
        return subtotal + subtotal * 0.10; // 10% service charge
    }
}

// 3. Creator (abstract)
abstract class RestaurantOrderCreator {
    // Factory method
    protected abstract Order createOrder();

    // Business logic που χρησιμοποιεί το factory method
    public void placeOrder(double subtotal) {
        Order order = createOrder();
        double total = order.getTotalWithFees(subtotal);
        order.process();
        System.out.println("Total to pay: $" + total);
    }
}

// 4. Concrete Creators
class DeliveryOrderCreator extends RestaurantOrderCreator {
    @Override
    protected Order createOrder() {
        return new DeliveryOrder();
    }
}

class TakeawayOrderCreator extends RestaurantOrderCreator {
    @Override
    protected Order createOrder() {
        return new TakeawayOrder();
    }
}

class DineInOrderCreator extends RestaurantOrderCreator {
    @Override
    protected Order createOrder() {
        return new DineInOrder();
    }
}

// 5. Client
public class RestaurantApp {
    public static void main(String[] args) {
        RestaurantOrderCreator creator;

        // Ο πελάτης επιλέγει delivery
        creator = new DeliveryOrderCreator();
        creator.placeOrder(20.00);

        System.out.println("---");

        // Ο πελάτης επιλέγει takeaway
        creator = new TakeawayOrderCreator();
        creator.placeOrder(20.00);

        System.out.println("---");

        // Ο πελάτης επιλέγει dine-in
        creator = new DineInOrderCreator();
        creator.placeOrder(20.00);
    }
}