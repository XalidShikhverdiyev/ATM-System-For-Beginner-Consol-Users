public class CustomerForWithdraw extends CustomerForDepozit {

    public CustomerForWithdraw(String name, String surname, double balance) {
        super(name, surname, balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Məbləğ müsbət olmalıdır");
        }
        if (amount > getBalance()) {
            throw new IllegalStateException("Hesabda kifayət qədər məbləğ yoxdur");
        }
        setBalance(getBalance() - amount);
    }

    @Override
    public String toString() {
        return "Name: " + getName() + "\n" +
                "Surname: " + getSurname() + "\n" +
                "Balance: " + getBalance() + " AZN";
    }
}