package practical;

import java.util.Scanner;

class product {
    int id;
    String name;
    double price;
    int stock;

    product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    void stockdisplay() {
        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Product Price: " + price);
        System.out.println("Product Stock: " + stock);
    }

    boolean checkStock(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            return true;
        }
        return false;
    }
}

class cart {

    product[] products = new product[3];
    int[] productQuantities = new int[3];

    int count = 0;

    // Add product
    boolean add(product p, int quantity) {

        if (!p.checkStock(quantity)) {
            System.out.println("Invalid quantity or insufficient stock");
            return false;
        }

        for (int i = 0; i < count; i++) {

            if (products[i].id == p.id) {

                if (productQuantities[i] + quantity > p.stock) {
                    System.out.println("Insufficient stock");
                    return false;
                }

                productQuantities[i] += quantity;
                return true;
            }
        }

        if (count == 3) {
            System.out.println("Cart is full");
            return false;
        }

        products[count] = p;
        productQuantities[count] = quantity;

        count++;

        return true;
    }

    // Remove product
    boolean remove(int id) {

        for (int i = 0; i < count; i++) {

            if (products[i].id == id) {

                for (int j = i; j < count - 1; j++) {

                    products[j] = products[j + 1];
                    productQuantities[j] = productQuantities[j + 1];
                }

                count--;

                products[count] = null;
                productQuantities[count] = 0;

                return true;
            }
        }

        System.out.println("Product not found in cart");
        return false;
    }

    // Calculate subtotal
    double subtotal() {

        double total = 0;

        for (int i = 0; i < count; i++) {

            total += products[i].price * productQuantities[i];
        }

        return total;
    }

    // Update stock after successful checkout
    boolean stockUpdate() {

        for (int i = 0; i < count; i++) {

            if (!products[i].checkStock(productQuantities[i])) {
                System.out.println("Stock unavailable for " + products[i].name);
                return false;
            }
        }

        for (int i = 0; i < count; i++) {

            products[i].stock -= productQuantities[i];
        }

        return true;
    }
}

class Bill {
    static int countBill = 1001;

    int billId;
    String customer;
    cart cart;
    boolean couponStatus = false;

    Bill() {
        billId = countBill++;
        cart = new cart();
    }

    void preview() {
        System.out.println("\n------ BILL PREVIEW ------");

        System.out.println("Bill ID: " + billId);
        System.out.println("Customer Name: " + customer);

        for (int i = 0; i < cart.count; i++) {

            System.out.println("\nProduct ID: " + cart.products[i].id);
            System.out.println("Product Name: " + cart.products[i].name);
            System.out.println("Price: " + cart.products[i].price);
            System.out.println("Quantity: " + cart.productQuantities[i]);

            double lineTotal = cart.products[i].price * cart.productQuantities[i];

            System.out.println("Line Total: " + lineTotal);
        }

        System.out.println("\nSubtotal: " + cart.subtotal());
        System.out.println("Coupon Applied: " + couponStatus);
    }
}

abstract class CustomerA {

    int customerId;
    String customerName;

    CustomerA(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    abstract double discountRate();
}

class regularCustomer extends CustomerA {

    regularCustomer(int customerId, String customerName) {
        super(customerId, customerName);
    }

    @Override
    double discountRate() {
        return 0.05;
    }
}

class primumCustomer extends CustomerA {

    primumCustomer(int customerId, String customerName) {
        super(customerId, customerName);
    }

    @Override
    double discountRate() {
        return 0.15;
    }
}

interface receipt {
    void generateReceipt();
}

abstract class payment implements receipt {

    double paymentAmount;
    double totalAmount;

    abstract void calculateFee();
}

class upipayment extends payment {

    @Override
    void calculateFee() {
        double fee = 0;
        totalAmount = paymentAmount + fee;
    }

    @Override
    public void generateReceipt() {
        System.out.println("\nUPI Payment Receipt");
        System.out.println("Payment Amount: " + paymentAmount);
        System.out.println("UPI Fee: 0");
        System.out.println("Final Amount: " + totalAmount);
        System.out.println("Payment: UPI (simulated successfully)");
    }
}

class cardpayment extends payment {

    @Override
    void calculateFee() {
        double fee = paymentAmount * 0.02;
        totalAmount = paymentAmount + fee;
    }

    @Override
    public void generateReceipt() {
        System.out.println("\nCard Payment Receipt");
        System.out.println("Payment Amount: " + paymentAmount);
        System.out.println("Card Fee (2%): " + (totalAmount - paymentAmount));
        System.out.println("Final Amount: " + totalAmount);
        System.out.println("Payment: Card (simulated successfully)");
    }
}

class cashpayment extends payment {

    @Override
    void calculateFee() {
        double fee = 50;
        totalAmount = paymentAmount + fee;
    }

    @Override
    public void generateReceipt() {
        System.out.println("\nCash Payment Receipt");
        System.out.println("Payment Amount: " + paymentAmount);
        System.out.println("Cash Fee: 50");
        System.out.println("Final Amount: " + totalAmount);
        System.out.println("Payment: Cash (collection pending)");
    }
}

class discount {

    double apply(double amount, double rate) {

        double discountAmount = amount * rate;

        double finalAmount = amount - discountAmount;

        return finalAmount;
    }

    double apply(double amount, double rate, double couponrate) {

        double discountAmount = amount * rate;

        double amountAfterDiscount = amount - discountAmount;

        double couponDiscount = amountAfterDiscount * couponrate;

        double finalAmount = amountAfterDiscount - couponDiscount;

        return finalAmount;
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Product catalogue
        product p1 = new product(101, "Keyboard", 1200.0, 5);
        product p2 = new product(102, "Mouse", 600.0, 10);
        product p3 = new product(103, "Headphones", 2000.0, 4);

        product[] catalogue = { p1, p2, p3 };

        int choice;

        do {
            System.out.println("\n========== RETAIL BILLING SYSTEM ==========");
            System.out.println("1. Create New Bill");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");

            choice = input.nextInt();

            if (choice == 1) {

                // Customer details
                System.out.println("\n===== CREATE NEW BILL =====");

                System.out.print("Enter Customer ID: ");
                int customerId = input.nextInt();
                input.nextLine();

                System.out.print("Enter Customer Name: ");
                String customerName = input.nextLine();

                System.out.println("1. Regular Customer");
                System.out.println("2. Premium Customer");
                System.out.print("Enter customer type: ");

                int customerType = input.nextInt();

                CustomerA customer;

                if (customerType == 1) {
                    customer = new regularCustomer(customerId, customerName);
                } else if (customerType == 2) {
                    customer = new primumCustomer(customerId, customerName);
                } else {
                    System.out.println("Invalid customer type.");
                    continue;
                }

                Bill b = new Bill();
                b.customer = customerName;

                System.out.println("\nBill created successfully!");
                System.out.println("Bill ID: " + b.billId);
                System.out.println("Customer ID: " + customer.customerId);
                System.out.println("Customer Name: " + customer.customerName);

                // Bill menu
                int billChoice;

                do {
                    System.out.println("\n========== BILL MENU ==========");
                    System.out.println("1. View Products");
                    System.out.println("2. Add Product");
                    System.out.println("3. Remove Product");
                    System.out.println("4. View Bill");
                    System.out.println("5. Apply Coupon");
                    System.out.println("6. Checkout");
                    System.out.println("7. Cancel Bill");
                    System.out.print("Enter choice: ");

                    billChoice = input.nextInt();

                    // 1. View products
                    if (billChoice == 1) {

                        System.out.println("\n===== AVAILABLE PRODUCTS =====");

                        for (int i = 0; i < catalogue.length; i++) {
                            catalogue[i].stockdisplay();
                            System.out.println("----------------------");
                        }
                    }

                    // 2. Add product
                    else if (billChoice == 2) {

                        System.out.print("Enter product ID: ");
                        int id = input.nextInt();

                        product selected = null;

                        for (int i = 0; i < catalogue.length; i++) {
                            if (catalogue[i].id == id) {
                                selected = catalogue[i];
                                break;
                            }
                        }

                        if (selected == null) {
                            System.out.println("Invalid Product ID");
                        } else {
                            System.out.print("Enter quantity: ");
                            int quantity = input.nextInt();

                            if (b.cart.add(selected, quantity)) {
                                System.out.println("Product added successfully.");
                            }
                        }
                    }

                    // 3. Remove product
                    else if (billChoice == 3) {

                        System.out.print("Enter product ID to remove: ");
                        int id = input.nextInt();

                        if (b.cart.remove(id)) {
                            System.out.println("Product removed successfully.");
                        } else {
                            System.out.println("Product not found in cart.");
                        }
                    }

                    // 4. View bill
                    else if (billChoice == 4) {

                        b.preview();

                        double amount = b.cart.subtotal();

                        discount d = new discount();

                        double finalAmount;

                        if (b.couponStatus) {
                            finalAmount = d.apply(
                                    amount, customer.discountRate(), 0.05);
                        } else {
                            finalAmount = d.apply(
                                    amount, customer.discountRate());
                        }

                        System.out.printf("Net Amount: %.2f%n", finalAmount);
                    }

                    // 5. Apply coupon
                    else if (billChoice == 5) {

                        if (b.couponStatus) {
                            System.out.println("Coupon already applied.");
                        } else {
                            b.couponStatus = true;
                            System.out.println("Coupon applied successfully!");
                            System.out.println("Additional 5% discount applied.");
                        }
                    }

                    // 6. Checkout
                    else if (billChoice == 6) {

                        if (b.cart.count == 0) {
                            System.out.println("Cart is empty. Add products first.");
                        } else {

                            b.preview();

                            double amount = b.cart.subtotal();

                            discount d = new discount();

                            double discountedAmount;

                            if (b.couponStatus) {
                                discountedAmount = d.apply(
                                        amount, customer.discountRate(), 0.05);
                            } else {
                                discountedAmount = d.apply(
                                        amount, customer.discountRate());
                            }

                            System.out.printf(
                                    "Discounted Amount: %.2f%n",
                                    discountedAmount);

                            System.out.println("\n===== PAYMENT MENU =====");
                            System.out.println("1. UPI");
                            System.out.println("2. Credit Card");
                            System.out.println("3. Cash on Delivery");
                            System.out.print("Choose payment method: ");

                            int paymentChoice = input.nextInt();

                            payment pay;

                            if (paymentChoice == 1) {
                                pay = new upipayment();
                                pay.paymentAmount = discountedAmount;
                            } else if (paymentChoice == 2) {
                                pay = new cardpayment();
                                pay.paymentAmount = discountedAmount;
                            } else if (paymentChoice == 3) {
                                pay = new cashpayment();
                                pay.paymentAmount = discountedAmount;
                            } else {
                                System.out.println("Invalid payment method.");
                                continue;
                            }

                            pay.calculateFee();

                            System.out.printf(
                                    "Final Payable Amount: %.2f%n",
                                    pay.totalAmount);

                            System.out.print(
                                    "Confirm checkout? (Y/N): ");

                            char confirm = input.next().charAt(0);

                            if (confirm == 'Y' || confirm == 'y') {

                                if (b.cart.stockUpdate()) {

                                    System.out.println("\n========== FINAL INVOICE ==========");

                                    b.preview();

                                    System.out.printf(
                                            "Discounted Amount: %.2f%n",
                                            discountedAmount);

                                    System.out.printf(
                                            "Final Payable: %.2f%n",
                                            pay.totalAmount);

                                    pay.generateReceipt();

                                    System.out.println("\n===== REMAINING STOCK =====");

                                    for (int i = 0; i < catalogue.length; i++) {
                                        catalogue[i].stockdisplay();
                                    }

                                    System.out.println(
                                            "\nBill closed. Returning to main menu...");

                                    billChoice = 7;

                                } else {
                                    System.out.println(
                                            "Stock unavailable. Please update your cart.");
                                }

                            } else if (confirm == 'N' || confirm == 'n') {
                                System.out.println(
                                        "Checkout cancelled. Returning to bill menu.");
                            } else {
                                System.out.println("Invalid confirmation.");
                            }
                        }
                    }

                    // 7. Cancel bill
                    else if (billChoice == 7) {
                        System.out.println("Bill cancelled.");
                    }

                    else {
                        System.out.println("Invalid bill menu choice.");
                    }

                } while (billChoice != 7);

            } else if (choice == 2) {

                System.out.println("Thank you for using the Retail Billing System!");

            } else {

                System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 2);

        input.close();
    }
}