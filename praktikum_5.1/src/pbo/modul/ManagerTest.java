package pbo.modul;

public class ManagerTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[3];
        staff[0] = new Employee("Antonio Rossi (Employee)", 2000000, 1, 10, 1989);
        staff[1] = new Manager("Maria Bianchi (Manager)", 2500000, 1, 12, 1991); // Objek Manager
        staff[2] = new Employee("Isabel Vidal (Employee)", 3000000, 1, 11, 1993);

        System.out.println("--- Gaji Awal ---");
        for (Employee e : staff) {
            e.print();
        }

        // Naikkan gaji semua staf sebesar 5%
        for (Employee e : staff) {
            e.raiseSalary(5);
        }

        System.out.println("\n--- Gaji Setelah Kenaikan 5% ---");
        System.out.println("(Perhatikan gaji Manager naik lebih tinggi karena ada bonus)");
        for (Employee e : staff) {
            e.print();
        }
    }
}
