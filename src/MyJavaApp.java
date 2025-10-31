public class MyJavaApp {
    public static String orderPizza(String pizzaType, String extraTopping) {
        String pizza = "Make a " + pizzaType + " pizza with " + extraTopping + ".";
        return pizza;
    }
    public static void main(String[] args) {
        // Call the function to order a pizza
        String firstPizza = orderPizza("Pepperoni", "Extra Cheese");
        System.out.println(firstPizza);

        String secondPizza = orderPizza("Chicken Fajita", "Extra Olives");
        System.out.println(secondPizza);
    }
}