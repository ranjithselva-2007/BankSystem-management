import java.util.Scanner;

class View {

    Scanner sc = new Scanner(System.in);

    public int menu() {

        System.out.println("\n===== BANK MENU =====");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. View Account");
        System.out.println("5. Exit");

        System.out.print("Enter Choice : ");
        return sc.nextInt();
    }

    public int getAccNo() {

        System.out.print("Enter Account Number : ");
        return sc.nextInt();
    }

    public String getName() {

        System.out.print("Enter Name : ");
        sc.nextLine();
        return sc.nextLine();
    }

    public double getAmount() {

        System.out.print("Enter Amount : ");
        return sc.nextDouble();
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }

    public void showAccount(Model m) {
        System.out.println(m);
    }
}