package Basic;

	import java.util.*;

	public class ShoppingCartSystem {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Store available products with prices
	        HashMap<String, Double> productPrice = new HashMap<>();
	        productPrice.put("Laptop", 50000.0);
	        productPrice.put("Mobile", 20000.0);
	        productPrice.put("Headphones", 2000.0);
	        productPrice.put("Keyboard", 1500.0);
	        productPrice.put("Mouse", 800.0);

	        // Store cart items with quantity
	        HashMap<String, Integer> cart = new HashMap<>();

	        // Store cart item names
	        ArrayList<String> cartItems = new ArrayList<>();

	        int choice;

	        do {
	            System.out.println("\n===== ONLINE SHOPPING CART =====");
	            System.out.println("1. View Products");
	            System.out.println("2. Add Item to Cart");
	            System.out.println("3. View Cart");
	            System.out.println("4. Calculate Total Price");
	            System.out.println("5. Exit");
	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();
	            sc.nextLine(); // consume newline

	            switch (choice) {

	                case 1:
	                    System.out.println("\nAvailable Products:");
	                    for (String product : productPrice.keySet()) {
	                        System.out.println(product + " - ₹" + productPrice.get(product));
	                    }
	                    break;

	                case 2:
	                    System.out.print("Enter product name to add: ");
	                    String item = sc.nextLine();

	                    if (productPrice.containsKey(item)) {
	                        System.out.print("Enter quantity: ");
	                        int qty = sc.nextInt();

	                        if (cart.containsKey(item)) {
	                            cart.put(item, cart.get(item) + qty);
	                        } else {
	                            cart.put(item, qty);
	                            cartItems.add(item);
	                        }

	                        System.out.println("Item added successfully!");
	                    } else {
	                        System.out.println("Product not found!");
	                    }
	                    break;

	                case 3:
	                    if (cart.isEmpty()) {
	                        System.out.println("Your cart is empty.");
	                    } else {
	                        System.out.println("\nItems in Cart:");
	                        for (String product : cartItems) {
	                            System.out.println(product + 
	                                    " | Quantity: " + cart.get(product) + 
	                                    " | Price per item: ₹" + productPrice.get(product));
	                        }
	                    }
	                    break;

	                case 4:
	                    double total = 0;
	                    for (String product : cart.keySet()) {
	                        total += productPrice.get(product) * cart.get(product);
	                    }
	                    System.out.println("Total Price: ₹" + total);
	                    break;

	                case 5:
	                    System.out.println("Thank you for shopping with us!");
	                    break;

	                default:
	                    System.out.println("Invalid choice. Try again.");
	            }

	        } while (choice != 5);

	        sc.close();
	    }
	

}
