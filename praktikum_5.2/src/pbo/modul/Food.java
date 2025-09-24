package pbo.modul;

public class Food extends Goods {
    private int calories;

    public Food(String description, double price, int calories) {
        super(description, price);
        this.calories = calories;
    }

    @Override
    public void display() {
        System.out.println("Nama: " + getDescription());
        System.out.println("Harga: Rp" + getPrice());
        System.out.println("Kalori: " + calories);
    }
}