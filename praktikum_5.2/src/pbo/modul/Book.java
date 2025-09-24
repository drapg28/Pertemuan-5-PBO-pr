package pbo.modul;

public class Book extends Goods implements Taxable {
    private String author;

    public Book(String description, double price, String author) {
        super(description, price);
        this.author = author;
    }

    @Override
    public double calculateTax() {
        return getPrice() * taxRate;
    }

    @Override
    public void display() {
        System.out.println("Judul: " + getDescription());
        System.out.println("Harga: Rp" + getPrice());
        System.out.println("Penulis: " + author);
        System.out.println("Pajak: Rp" + calculateTax());
    }
}
