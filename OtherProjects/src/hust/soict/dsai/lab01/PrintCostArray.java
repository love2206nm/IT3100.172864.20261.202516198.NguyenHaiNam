package hust.soict.dsai.lab01;

public class PrintCostArray {
    public static void main(String[] args) {
        double cost[] = { 20.5, 10.4, 9.8, 30.45, 25.4 };

        for (int i = 0; i < cost.length; i++) {
            System.out.println(cost[i]);
        }
        System.out.println("Number of the items: " + cost.length);
        System.exit(0);
    }
}
