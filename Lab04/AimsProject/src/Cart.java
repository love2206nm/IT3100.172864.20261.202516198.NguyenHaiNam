public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    private DigitalVideoDisc itemsOrdered[] = new DigitalVideoDisc[MAX_NUMBERS_ORDERED];
    private int qtyOrdered = 0;

    // 1. Thêm 1 đĩa vào giỏ
    public void addDigitalVideoDisc(DigitalVideoDisc disc) {
        if (qtyOrdered >= MAX_NUMBERS_ORDERED) {
            System.out.println("The cart is almost full! Cannot add more items.");
        } else {
            itemsOrdered[qtyOrdered] = disc;
            qtyOrdered++;
            System.out.println("The disc \"" + disc.getTitle() + "\" has been added.");
            if (qtyOrdered == MAX_NUMBERS_ORDERED) {
                System.out.println("The cart is now full.");
            }
        }
    }

    // 2. Overload: Thêm một danh sách mảng các đĩa (Mục 9.1)
    public void addDigitalVideoDisc(DigitalVideoDisc[] dvdList) {
        if (dvdList == null || dvdList.length == 0) {
            System.out.println("No discs to add.");
            return;
        }
        for (DigitalVideoDisc disc : dvdList) {
            if (qtyOrdered >= MAX_NUMBERS_ORDERED) {
                System.out.println("The cart is full! Could not add the rest of the discs.");
                break;
            }
            addDigitalVideoDisc(disc);
        }
    }

    // 3. Overload: Thêm số lượng tham số tuỳ ý (varargs) (Mục 9.1)
    // Lưu ý: Java không cho phép cùng lúc tồn tại cả (DigitalVideoDisc[]) và (DigitalVideoDisc...)
    // vì chúng có cùng byte-code signature. Trong bài thực hành, bạn có thể triển khai varargs
    // thay thế cho mảng hoặc tạo tên hàm riêng biệt nếu cần giữ cả hai.
    /*
    public void addDigitalVideoDisc(DigitalVideoDisc... dvdList) {
        for (DigitalVideoDisc disc : dvdList) {
            addDigitalVideoDisc(disc);
        }
    }
    */

    // 4. Overload: Thêm đúng 2 đĩa (Mục 9.2)
    public void addDigitalVideoDisc(DigitalVideoDisc dvd1, DigitalVideoDisc dvd2) {
        addDigitalVideoDisc(dvd1);
        addDigitalVideoDisc(dvd2);
    }

    // Xoá đĩa khỏi giỏ
    public void removeDigitalVideoDisc(DigitalVideoDisc disc) {
        int foundIndex = -1;
        for (int i = 0; i < qtyOrdered; i++) {
            if (itemsOrdered[i] == disc) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex == -1) {
            System.out.println("The disc was not found in the cart.");
        } else {
            // Dồn các phần tử sau lên trước để không bị trống mảng
            for (int i = foundIndex; i < qtyOrdered - 1; i++) {
                itemsOrdered[i] = itemsOrdered[i + 1];
            }
            itemsOrdered[qtyOrdered - 1] = null;
            qtyOrdered--;
            System.out.println("The disc \"" + disc.getTitle() + "\" has been removed.");
        }
    }

    // Tính tổng tiền giỏ hàng
    public float totalCost() {
        float total = 0.0f;
        for (int i = 0; i < qtyOrdered; i++) {
            total += itemsOrdered[i].getCost();
        }
        return total;
    }

    // Hiển thị danh sách giỏ hàng theo đúng format yêu cầu ở Mục 7
    public void printCart() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");
        for (int i = 0; i < qtyOrdered; i++) {
            System.out.printf("%d. %s - %.2f $\n", (i + 1), itemsOrdered[i].getTitle(), itemsOrdered[i].getCost());
        }
        System.out.printf("Total Cost is: %.2f $\n", totalCost());
        System.out.println("**************************************************");
    }
}