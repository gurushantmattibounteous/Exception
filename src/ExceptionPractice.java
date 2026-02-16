public class ExceptionPractice {

    public static void main(String[] args) {

        try {
            double result = squareRoot(-9);
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("Error " + e.getMessage());
        }

        try {
            withdraw(2000);
        } catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Program continues...");
    }

    public static double squareRoot(int number) throws Exception {
        if (number < 0) {
            throw new Exception("Negative number not allowed");
        }

        return Math.sqrt(number);
    }

    public static void withdraw(int amount) throws InvalidAmountException {

        if (amount > 2000) {
            throw new InvalidAmountException("Withdrawal limit exceeded!");
        }

        System.out.println("Withdrawal successful");
    }
}