public class AtmSystem {
    private String name;
    private String surname;
    private final int pin = 4321;
    private double balance;

    public AtmSystem(String name, String surname, double balance) {
        this.name = name;
        this.surname = surname;
        this.balance = balance;
    }

    public boolean checkPin(int input) {
        return pin == input;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}