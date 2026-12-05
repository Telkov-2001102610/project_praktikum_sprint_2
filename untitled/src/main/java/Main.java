import model.Apple;
import model.Food;
import model.Meat;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100);
        Apple redApple = new Apple(10, 50, "red");
        Apple greenApple = new Apple(8, 60, "green");

        Food[] products = {meat, redApple, greenApple};

        ShoppingCart shoppingCart = new ShoppingCart(products);

        System.out.println("Общая сумма всех товаров без скидки: " + shoppingCart.getTotalPrice() + " рублей");
        System.out.println("Общая сумма всех товаров со скидкой: " + shoppingCart.getTotalPriceWithDiscount() + " рублей");
        System.out.println("Сумма вегетарианских товаров без скидки: " + shoppingCart.getVegetarianTotalPrice() + " рублей");

    }
}
