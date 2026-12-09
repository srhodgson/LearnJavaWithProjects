package Part01.Chapter01;

public class HelloWorld {
    static void main(String[] args) {
        String greeting = "Hello, world!";
        System.out.println(greeting);

        int number = 5;
        int doubled = doubleNumber(number);
        System.out.println("The doubled number is: " + doubled);
    }

    public static int doubleNumber(int input) {
        return input * 2;
    }
}
