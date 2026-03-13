public class mainn {

    public static void main(String[] args) {

        Account a1 = new Account(101, "John", 500);

        a1.deposit(200);

        try {
            a1.withdraw(800);
        }
        catch(InvalidAmountException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(a1.getBalance());

    }

}