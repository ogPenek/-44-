package park;

public class Main {
    public static void main(String[] args) {
        Attraction rollerCoaster = new Attraction("Американські гірки", "екстремальний", 20, 150);
        Visitor ivan = new Visitor("Іван", 25);
        Operator petro = new Operator("Петро", 30, 5, "Американські гірки");
        Technician oleg = new Technician("Олег", 40, 10, "механік");
        TransactionHistory transaction = new TransactionHistory("Ivan", 150);

        System.out.println("=== Демонстрація роботи застосунку ===\n");

        rollerCoaster.displayInfo();
        rollerCoaster.open();
        rollerCoaster.close();

        ivan.greet();
        ivan.visitAttraction(rollerCoaster);

        petro.greet();
        petro.work();
        petro.work();

        oleg.greet();
        oleg.work();
        oleg.work();

        transaction.displayInfo();
        transaction.refund();

        System.out.println("\n=== Тест toString() для всіх класів ===");
        System.out.println(rollerCoaster);
        System.out.println(ivan);
        System.out.println(petro);
        System.out.println(oleg);
        System.out.println(transaction);
    }
}
