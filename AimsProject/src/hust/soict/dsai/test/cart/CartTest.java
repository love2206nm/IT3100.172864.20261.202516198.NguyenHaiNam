package hust.soict.dsai.test.cart;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.DigitalVideoDisc;

public class CartTest {
    public static void main(String[] args) {
        Cart cart = new Cart();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        cart.addMedia(dvd1);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        cart.addMedia(dvd2);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Animation", "Aladin", 18.99f);
        cart.addMedia(dvd3);
        cart.print();
        System.out.println("\n--- Search by ID (2) ---");
        cart.searchById(2);
        System.out.println("--- Search by ID (99) ---");
        cart.searchById(99);

        System.out.println("\n--- Search by Title (\"Star\") ---");
        cart.searchByTitle("Star");
        System.out.println("--- Search by Title (\"Matrix\") ---");
        cart.searchByTitle("Matrix");
    }
}
