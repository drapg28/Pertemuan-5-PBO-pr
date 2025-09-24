package pbo.modul;

public class main {
    public static void main(String[] args) {
        // Membuat objek dari setiap kelas
        Food food = new Food("Paket Nasi Ayam", 25000, 500);
        Book book = new Book("Laskar Pelangi", 80000, "Andrea Hirata");
        Toy toy = new Toy("Tamiya", 150000, 10);

        System.out.println("--- Detail Item ---");

        System.out.println("\n[Makanan]");
        food.display();

        System.out.println("\n[Buku]");
        book.display();

        System.out.println("\n[Mainan]");
        toy.display();
    }
}
