import java.util.Scanner;

public class CanteenChaos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("🍔 Welcome to the College Canteen Simulation! 🍔");
        System.out.print("Enter your name: ");
            String name = sc.nextLine();

            System.out.println("Hi " + name + "! What would you like to order?");

        try {

            System.out.println("1. Samosa (₹20)");
            System.out.println("2. Pizza (₹100)");
            System.out.println("3. Sandwich (₹50)");
            System.out.print("Enter choice (1-3): ");
            int choice = sc.nextInt();
           
            // throw Illegal Argument exception if Invalid choice
                int price;
                switch(choice){
                    case 1:
                        price = 20;
                        break;
                    case 2:
                        price = 100;
                        break;
                    case 3:
                        price = 50;
                        break;
                    default:

                        throw new IllegalArgumentException("Invalid choice!");
                }
               
               
               

                System.out.print("Enter amount of money you have: ₹");
                int money = sc.nextInt();

                // throw arithmetic exception if Insufficient money

                if (money < price) {
                    throw new ArithmeticException("Insufficient money!");
                }
               
               
               
               
               
                // throw NullPointer exception if QR Code not working
                System.out.println("Processing your payment...");

               
                if (Math.random() < 0.2) {  // 20% chance of machine failure
                    throw new NullPointerException("QR Code not working");
                } else {
                    System.out.println("✅ Omentt uccessful!");

                }



               
                // throw custom exception if food not available
                if (Math.random() < 0.3) { // 30% chance item unavailable
                    throw new FoodNotAvailableException("Sorry! That item is sold out.");
                }

                System.out.println("✅ Order Successful!");

                System.out.println("Enjoy your food, " + name + "! 🍴");



            } catch (FoodNotAvailableException e) {
                System.out.println("😢 " + e.getMessage());
            } catch (NullPointerException e) {
                System.out.println("⚙ Machine Error: " + e.getMessage());
            } catch (ArithmeticException e) {
                System.out.println("💸 Transaction Failed: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Invalid input: " + e.getMessage());
            }

            catch (Exception e) {
// Hide quoted text
                System.out.println("Something went terribly wrong! 😅 " + e);
            } finally {
                System.out.println("🕒 Canteen closed for the day.     Come again tomorrow!");
            }

            sc.close();
    }
}

// Custom exception (our special rule)
class FoodNotAvailableException extends Exception {
    public FoodNotAvailableException(String message) {
        super(message);}
}
