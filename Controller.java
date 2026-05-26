import java.util.ArrayList;
class Controller {

    ArrayList<Model> accounts = new ArrayList<>();
    View view = new View();

    public void start() {

        while (true) {

            int choice = view.menu();

            switch (choice) {

                case 1:
                    createAccount();
                    break;

                case 2:
                    deposit();
                    break;

                case 3:
                    withdraw();
                    break;

                case 4:
                    viewAccount();
                    break;

                case 5:
                    System.out.println("Thank You...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    void createAccount() {

        int accNo = view.getAccNo();
        String name = view.getName();
        double balance = view.getAmount();

        Model m = new Model(accNo, name, balance);

        accounts.add(m);

        view.showMessage("Account Created Successfully");
    }

    Model findAccount(int accNo) {

        for (Model m : accounts) {

            if (m.getAccNo() == accNo) {
                return m;
            }
        }

        return null;
    }

    void deposit() {

        int accNo = view.getAccNo();
        double amount = view.getAmount();

        Model m = findAccount(accNo);

        if (m != null) {

            m.deposit(amount);
            view.showMessage("Deposit Successful");

        } else {

            view.showMessage("Account Not Found");
        }
    }

    void withdraw() {

        int accNo = view.getAccNo();
        double amount = view.getAmount();

        Model m = findAccount(accNo);

        if (m != null && m.withdraw(amount)) {

            view.showMessage("Withdraw Successful");

        } else {

            view.showMessage("Transaction Failed");
        }
    }

    void viewAccount() {

        int accNo = view.getAccNo();

        Model m = findAccount(accNo);

        if (m != null) {

            view.showAccount(m);

        } else {

            view.showMessage("Account Not Found");
        }
    }
} 
    

