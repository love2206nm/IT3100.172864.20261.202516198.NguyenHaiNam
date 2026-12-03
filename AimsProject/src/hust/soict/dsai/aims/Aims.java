package hust.soict.dsai.aims;

import java.util.Scanner;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import hust.soict.dsai.aims.media.Track;
import hust.soict.dsai.aims.store.Store;

public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner scanner = new Scanner(System.in);

    public static void showMenu() {
        System.out.println("AIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }

    public static void storeMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }

    public static void mediaDetailsMenu(boolean isPlayable) {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        if (isPlayable) {
            System.out.println("2. Play");
        }
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println(isPlayable ? "Please choose a number: 0-1-2" : "Please choose a number: 0-1");
    }

    public static void cartMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter media in cart");
        System.out.println("2. Sort media in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }

    private static int readInt() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please re-enter: ");
            }
        }
    }

    private static float readFloat() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Float.parseFloat(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid float. Please re-enter: ");
            }
        }
    }

    private static void initSampleStore() {
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        Book book1 = new Book("Clean Code", "Programming", 29.99f);
        book1.addAuthor("Robert C. Martin");
        CompactDisc cd1 = new CompactDisc("Thriller", "Pop", "Michael Jackson", "Quincy Jones", 15.99f);
        cd1.addTrack(new Track("Thriller", 357));
        cd1.addTrack(new Track("Beat It", 258));

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(book1);
        store.addMedia(cd1);
    }

    private static void handleViewStore() {
        while (true) {
            store.printStore();
            storeMenu();
            int choice = readInt();
            switch (choice) {
                case 1:
                    handleMediaDetails();
                    break;
                case 2:
                    handleAddToCartFromStore();
                    break;
                case 3:
                    handlePlayFromStore();
                    break;
                case 4:
                    handleSeeCurrentCart();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void handleMediaDetails() {
        System.out.print("Enter the title of the media: ");
        String title = scanner.nextLine();
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Media \"" + title + "\" was not found in the store.");
            return;
        }
        System.out.println(media.toString());
        boolean isPlayable = media instanceof Playable;
        while (true) {
            mediaDetailsMenu(isPlayable);
            int choice = readInt();
            if (choice == 1) {
                cart.addMedia(media);
                if (media instanceof DigitalVideoDisc) {
                    System.out.println("Number of DVDs in current cart: " + cart.countDVDs());
                }
            } else if (choice == 2 && isPlayable) {
                ((Playable) media).play();
            } else if (choice == 0) {
                return;
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    private static void handleAddToCartFromStore() {
        System.out.print("Enter the title of the media to add to cart: ");
        String title = scanner.nextLine();
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Media \"" + title + "\" was not found in the store.");
            return;
        }
        cart.addMedia(media);
        if (media instanceof DigitalVideoDisc) {
            System.out.println("Number of DVDs in current cart: " + cart.countDVDs());
        }
    }

    private static void handlePlayFromStore() {
        System.out.print("Enter the title of the media to play: ");
        String title = scanner.nextLine();
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Media \"" + title + "\" was not found in the store.");
            return;
        }
        if (media instanceof Playable) {
            ((Playable) media).play();
        } else {
            System.out.println("This media type cannot be played.");
        }
    }

    private static void handleUpdateStore() {
        System.out.println("1. Add a media to store");
        System.out.println("2. Remove a media from store");
        System.out.println("0. Back");
        System.out.print("Choose an option: ");
        int choice = readInt();
        if (choice == 1) {
            System.out.println("Select media type (1. DVD, 2. CD, 3. Book): ");
            int type = readInt();
            System.out.print("Enter title: ");
            String title = scanner.nextLine();
            System.out.print("Enter category: ");
            String category = scanner.nextLine();
            System.out.print("Enter cost: ");
            float cost = readFloat();

            if (type == 1) {
                System.out.print("Enter director: ");
                String director = scanner.nextLine();
                System.out.print("Enter length: ");
                int length = readInt();
                store.addMedia(new DigitalVideoDisc(title, category, director, length, cost));
            } else if (type == 2) {
                System.out.print("Enter artist: ");
                String artist = scanner.nextLine();
                System.out.print("Enter director: ");
                String director = scanner.nextLine();
                CompactDisc cd = new CompactDisc(title, category, artist, director, cost);
                System.out.print("Number of tracks: ");
                int n = readInt();
                for (int i = 0; i < n; i++) {
                    System.out.print("Track " + (i + 1) + " title: ");
                    String tTitle = scanner.nextLine();
                    System.out.print("Track " + (i + 1) + " length: ");
                    int tLen = readInt();
                    cd.addTrack(new Track(tTitle, tLen));
                }
                store.addMedia(cd);
            } else if (type == 3) {
                Book book = new Book(title, category, cost);
                System.out.print("Number of authors: ");
                int n = readInt();
                for (int i = 0; i < n; i++) {
                    System.out.print("Author " + (i + 1) + ": ");
                    book.addAuthor(scanner.nextLine());
                }
                store.addMedia(book);
            } else {
                System.out.println("Invalid media type.");
            }
        } else if (choice == 2) {
            System.out.print("Enter the title of the media to remove: ");
            String title = scanner.nextLine();
            Media media = store.findByTitle(title);
            if (media != null) {
                store.removeMedia(media);
            } else {
                System.out.println("Media \"" + title + "\" was not found in the store.");
            }
        }
    }

    private static void handleSeeCurrentCart() {
        while (true) {
            cart.print();
            cartMenu();
            int choice = readInt();
            switch (choice) {
                case 1:
                    System.out.println("Filter by: 1. ID | 2. Title");
                    int fChoice = readInt();
                    if (fChoice == 1) {
                        System.out.print("Enter ID: ");
                        cart.searchById(readInt());
                    } else if (fChoice == 2) {
                        System.out.print("Enter title: ");
                        cart.searchByTitle(scanner.nextLine());
                    } else {
                        System.out.println("Invalid filter option.");
                    }
                    break;
                case 2:
                    System.out.println("Sort by: 1. Title | 2. Cost");
                    int sChoice = readInt();
                    if (sChoice == 1) {
                        cart.sortByTitle();
                        System.out.println("Cart sorted by title.");
                    } else if (sChoice == 2) {
                        cart.sortByCost();
                        System.out.println("Cart sorted by cost.");
                    } else {
                        System.out.println("Invalid sort option.");
                    }
                    break;
                case 3:
                    System.out.print("Enter the title of the media to remove: ");
                    Media toRemove = cart.findByTitle(scanner.nextLine());
                    cart.removeMedia(toRemove);
                    break;
                case 4:
                    System.out.print("Enter the title of the media to play: ");
                    Media toPlay = cart.findByTitle(scanner.nextLine());
                    if (toPlay == null) {
                        System.out.println("Media not found in cart.");
                    } else if (toPlay instanceof Playable) {
                        ((Playable) toPlay).play();
                    } else {
                        System.out.println("This media type cannot be played.");
                    }
                    break;
                case 5:
                    System.out.println("An order has been created! Thank you for shopping with AIMS.");
                    cart.emptyCart();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    public static void main(String[] args) {
        initSampleStore();
        while (true) {
            showMenu();
            int choice = readInt();
            switch (choice) {
                case 1:
                    handleViewStore();
                    break;
                case 2:
                    handleUpdateStore();
                    break;
                case 3:
                    handleSeeCurrentCart();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
