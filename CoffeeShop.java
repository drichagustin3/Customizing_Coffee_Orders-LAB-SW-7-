public class CoffeeShop {
    public static void main(String[] args) {
        // Order 1: Plain Black Coffee
        Coffee order1 = new BlackCoffee();
        System.out.println("Order: " + order1.getDescription());
        System.out.printf("Total Cost: ₱ %.2f\n\n", order1.getCost());

        // Order 2: Black Coffee wrapped with Milk, then wrapped with Caramel Syrup
        Coffee order2 = new CaramelSyrup(new Milk(new BlackCoffee()));
        System.out.println("Order: " + order2.getDescription());
        System.out.printf("Total Cost: ₱ %.2f\n", order2.getCost());
    }
}