import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //String userName = "Alex";
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your first name:");
        String firstName = input.nextLine();

        System.out.println("What is your age");
        int age = input.nextInt();
        int birthYear = 2025 - age;

        System.out.println("Hi " + firstName + "! Welcome to the math quiz.");
        System.out.println("Your age is " + age + " years and you were born in " + birthYear);
        System.out.println(firstName + ", can you answer the following questions?");
        System.out.println("Congratulations " + firstName + ", on scoring 5 marks!");
    }
}