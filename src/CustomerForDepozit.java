public class CustomerForDepozit extends AtmSystem {

    public CustomerForDepozit(String name, String surname, double balance) {
        super(name, surname, balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Məbləğ müsbət olmalıdır");
        }
        setBalance(getBalance() + amount);
    }

    @Override
    public String toString() {
        return "Name: " + getName() + "\n" +
                "Surname: " + getSurname() + "\n" +
                "Balance: " + getBalance() + " AZN";
    }
}