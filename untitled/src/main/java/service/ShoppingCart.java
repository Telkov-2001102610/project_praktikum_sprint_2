package service;

import model.Food;
import model.Discountable;

public class ShoppingCart {

    private Food[] products;

    public ShoppingCart(Food[] products) {
        this.products = products;
    }

    public double getTotalPrice() {
        double total = 0;

        for(Food product : products) {
            total += product.getAmount() * product.getPrice();
        }

        return total;
    }

    public double getTotalPriceWithDiscount() {
        double total = 0;

        for(Food product : products) {
            total += (product.getAmount() * product.getPrice()) * (1 - product.getDiscount() / 100);
        }

        return total;
    }

    public double getVegetarianTotalPrice() {
        double total = 0;

        for(Food product : products) {
            if(product.isVegetarian()) {
                total += product.getAmount() * product.getPrice();
            }
        }

        return total;
    }

}
