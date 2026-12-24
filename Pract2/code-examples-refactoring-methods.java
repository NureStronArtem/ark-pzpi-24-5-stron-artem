// 1. Replace Conditional with Polymorphism: код до рефакторинґу
double cost(String type, double w) {
    switch (type) {
        case "COURIER": return 80 + w * 10;
        case "POST": return 40 + w * 5;
        case "DRONE": return 150 + w * 20;
        default: throw new IllegalArgumentException();
    }
}

int days(String type) {
    switch (type) {
        case "COURIER": return 1;
        case "POST": return 4;
        case "DRONE": return 1;
        default: throw new IllegalArgumentException();
    }
}

// 2. Replace Conditional with Polymorphism: код після рефакторинґу
public interface Delivery {
    double cost(double w);
    int days();
}

class Courier implements Delivery {
    public double cost(double w) { return 80 + w * 10; }
    public int days() { return 1; }
}

class Post implements Delivery {
    public double cost(double w) { return 40 + w * 5; }
    public int days() { return 4; }
}

class Drone implements Delivery {
    public double cost(double w) { return 150 + w * 20; }
    public int days() { return 1; }
}

// 3. Replace Constructor with Factory Method: код до рефакторинґу
// OrderService
Delivery d;
if (type.equals("COURIER"))
    d = new Courier();
else if (type.equals("POST"))
    d = new Post();
else if (type.equals("DRONE"))
    d = new Drone();
else
    throw new IllegalArgumentException(type);
// ReturnService: той самий блок ще раз

// 4. Replace Constructor with Factory Method: код після рефакторинґу
public interface Delivery {
    static Delivery create(String type) {
        return switch (type) {
            case "COURIER" -> new Courier();
            case "POST" -> new Post();
            case "DRONE" -> new Drone();
            default -> throw new IllegalArgumentException(type);
        };
    }

    double cost(double w);
    int days();
}

// OrderService, ReturnService
Delivery d = Delivery.create(type);

// 5. Розрахунок загальної вартості до застосування Split Temporary Variable
double total(double price, int qty, double w, Delivery d) {
    double temp = price * qty;
    System.out.println("Товари: " + temp);
    temp = d.cost(w);
    System.out.println("Доставка: " + temp);
    temp = price * qty + temp;
    return temp;
}

// 6. Розрахунок загальної вартості після застосування Split Temporary Variable
double total(double price, int qty, double w, Delivery d) {
    final double goodsCost = price * qty;
    System.out.println("Товари: " + goodsCost);
    final double deliveryCost = d.cost(w);
    System.out.println("Доставка: " + deliveryCost);
    final double totalCost = goodsCost + deliveryCost;
    return totalCost;
}
