import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CustomerForWithdraw cfw = new CustomerForWithdraw("Xalid", "Shikhverdiyev", 30);

        System.out.println("Ad: " + cfw.getName());
        System.out.println("Soyad: " + cfw.getSurname());

        System.out.print("PIN daxil edin: ");
        int pin = scanner.nextInt();

        if (!cfw.checkPin(pin)) {
            System.out.println("PIN düzgün deyil");
            return;
        }

        System.out.println("Balans: " + cfw.getBalance() + " AZN");

        System.out.println("1 - Pul çıxarmaq");
        System.out.println("2 - Pul yatırmaq");
        System.out.print("Seçim: ");
        int choice = scanner.nextInt();

        try {
            switch (choice) {
                case 1 -> {
                    System.out.print("Çıxarılacaq məbləğ: ");
                    cfw.withdraw(scanner.nextDouble());
                    System.out.println("Pul çıxarıldı");
                }
                case 2 -> {
                    System.out.print("Yatırılacaq məbləğ: ");
                    cfw.deposit(scanner.nextDouble());
                    System.out.println("Pul yatırıldı");
                }
                default -> {
                    System.out.println("Yanlış seçim");
                    return;
                }
            }
            System.out.println("Yeni balans: " + cfw.getBalance() + " AZN");
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}