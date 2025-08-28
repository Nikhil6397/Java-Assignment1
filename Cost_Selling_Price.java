// Accept cost price and selling price of a product from user and display profit or loss percentage

import java.util.*;

public class Cost_Selling_Price {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter cost price: ");
        double costPrice = sc.nextInt();

        System.out.print("Enter selling price: ");
        int sellPrice = sc.nextInt();

        if (sellPrice > costPrice) {
            double profit = sellPrice - costPrice;
            double percentage = (profit * 100) / costPrice;
            System.out.println("Profit Percentage : " + percentage);
        } else {
            double loss = costPrice - sellPrice;
            double percentage = (loss * 100) / costPrice;
            System.out.println("Loss Percentage " + percentage);
        }
    }
}
