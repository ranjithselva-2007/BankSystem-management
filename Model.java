class Model {

    private int accNo;
    private String name;
    private double balance;

    public Model(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    public int getAccNo() {
        return accNo;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {

        if (amount <= balance) {
            balance -= amount;
            return true;
        }

        return false;
    }

    @Override
    public String toString() {

        return "\nAccount Number : " + accNo +
               "\nName           : " + name +
               "\nBalance        : " + balance;
    }
}