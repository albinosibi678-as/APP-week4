import java.util.Scanner;

class Product {
    int productId;
    String productName;
    double price;
    int quantity;

    Product(int productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    void displayBill() {
        double totalPrice = price * quantity;
        double discount;

        if (totalPrice >= 5000) {
            discount = totalPrice * 0.10;
        } else {
            discount = totalPrice * 0.05;
        }

        double finalPrice = totalPrice - discount;

        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + productName);
        System.out.printf("Total Price: Rs.%.2f%n", totalPrice);
        System.out.printf("Discount: Rs.%.2f%n", discount);
        System.out.printf("Final Price: Rs.%.2f%n", finalPrice);
        System.out.println("--------------------------------");
    }

    double getTotalPrice() {
        return price * quantity;
    }

    double getDiscount() {
        double totalPrice = price * quantity;

        if (totalPrice >= 5000) {
            return totalPrice * 0.10;
        } else {
            return totalPrice * 0.05;
        }
    }

    double getFinalPrice() {
        return getTotalPrice() - getDiscount();
    }
}

public class ProductBillingSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Product[] products = new Product[5];

        for (int i = 0; i < 5; i++) {

            System.out.println("\nEnter details of Product " + (i + 1));

            System.out.print("Product ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Product Name: ");
            String name = sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();

            System.out.print("Quantity: ");
            int quantity = sc.nextInt();

            products[i] = new Product(id, name, price, quantity);
        }

        double grandTotal = 0;
        double totalDiscount = 0;
        double grandFinalPrice = 0;

        System.out.println("\n========== PRODUCT BILL ==========");

        for (int i = 0; i < 5; i++) {

            products[i].displayBill();

            grandTotal += products[i].getTotalPrice();
            totalDiscount += products[i].getDiscount();
            grandFinalPrice += products[i].getFinalPrice();
        }

        System.out.println("\n========== BILL SUMMARY ==========");

        System.out.printf("Total Price: Rs.%.2f%n", grandTotal);
        System.out.printf("Total Discount: Rs.%.2f%n", totalDiscount);
        System.out.printf("Final Price: Rs.%.2f%n", grandFinalPrice);

        sc.close();
    }
}