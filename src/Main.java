

public class Main {
    public static void main(String[] args) {

        PaymentProcessor proc = new PaymentProcessor();

        Payment p1 = new Payment("1", 10, "USD", StatusEnum.SUCCESS);
        Payment p2 = new Payment("2", 1000, "USD", StatusEnum.SUCCESS);
        Payment p3 = new Payment("3", 45.3, "USD", StatusEnum.SUCCESS);
        Payment p4 = new Payment("4", 100, "USD", StatusEnum.FAILED);
        Payment p5 = new Payment("5", 100, "USD", StatusEnum.PENDING);


        proc.addPayment(p1);
        proc.addPayment(p2);
        proc.addPayment(p3);
        proc.addPayment(p4);
        proc.addPayment(p5);

        System.out.println("Total Number of Payments: " + proc.getNumberOfPayments());
        System.out.println("Total Amount of successful payments: " + proc.getAmountOfSuccessfulPayments());
        System.out.println("Average amount of successful payments: " + proc.getAverageOfSuccessfulPayments());
        System.out.println("Filter by status: " + proc.getPaymentByStatus(StatusEnum.SUCCESS));

    }
}




/*

Title: Payment Statistics Calculator

Scenario:
You are asked to implement a small Java program that processes a list of Payment objects. Each payment has:
- `id` (String)
- `amount` (double)
- `currency` (String)
- `status` (enum: `PENDING`, `SUCCESS`, `FAILED`)

Requirements:
1. Create the `Payment` class with proper encapsulation and `toString()`.
2. Implement a `PaymentProcessor` class with methods to:
- Add a new payment.
- Retrieve all payments.
- Retrieve payments filtered by status.
- Calculate statistics:
    - Total number of payments.
    - Total amount of successful payments.
    - Average amount of successful payments.
3. Demonstrate usage in a `main()` method:
- Create a few sample payments.
- Process them.
- Print statistics.
4. Bonus (if time allows):
- Sort payments by amount (descending).
- Use Java Streams to implement filtering and statistics.
- Add a simple concurrency simulation: process payments in parallel using `CompletableFuture` or `parallelStream()`.
* */