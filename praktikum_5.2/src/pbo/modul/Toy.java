package pbo.modul;

public class Toy extends Goods implements Taxable {
    private int minimumAge;

    public Toy(String description, double price, int minimumAge) {
        super(description, price);
        this.minimumAge = minimumAge;
    }

    @Override
    public double calculateTax() {
        return getPrice() * taxRate;
    }

    @Override
    public void display() {
        System.out.println("Nama Mainan: " + getDescription());
        System.out.println("Harga: Rp" + getPrice());
        System.out.println("Usia Minimum: " + minimumAge);
        System.out.println("Pajak: Rp" + calculateTax());
    }
}
