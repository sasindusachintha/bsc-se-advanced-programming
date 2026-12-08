interface Discount {
    double calculateDiscount(double amount);
}

// 10% Student Discount
class StudentDiscount implements Discount {

    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.10;
    }
}

// 20% Staff Discount
class StaffDiscount implements Discount {

    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.20;
    }
}

// No Discount
class NoDiscount implements Discount {

    @Override
    public double calculateDiscount(double amount) {
        return 0;
    }
}

// 25% Senior Discount
class SeniorDiscount implements Discount {

    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.25;
    }
}

// Order Class
class Order {

    private String customerName;
    private double amount;
    private Discount discount;

    public Order(String customerName, double amount, Discount discount) {
        this.customerName = customerName;
        this.amount = amount;
        this.discount = discount;
    }

    public double calculateTotal() {
        return amount - discount.calculateDiscount(amount);
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getAmount() {
        return amount;
    }
}

// Bill Printer Class
class BillPrinter {

    public void print(Order order) {

        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Amount: " + order.getAmount());
        System.out.println("Total: " + order.calculateTotal());

        System.out.println("----------------------");
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        Order order1 = new Order("Kasun", 5000, new StudentDiscount());

        Order order2 = new Order("Kamala", 5000, new StaffDiscount());

        Order order3 = new Order("Sunil", 5000, new NoDiscount());

        Order order4 = new Order("Ranjith", 5000, new SeniorDiscount());

        BillPrinter printer = new BillPrinter();

        printer.print(order1);
        printer.print(order2);
        printer.print(order3);
        printer.print(order4);
    }
}