import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100);
        Apple redApple = new Apple(10, 50, Colour.RED);
        Apple greenApple = new Apple(8, 60, Colour.GREEN);

        Food[] products = {meat, redApple, greenApple};

        ShoppingCart shoppingCart = new ShoppingCart(products);

        System.out.printf("Общая сумма всех товаров без скидки: %s рублей%n", shoppingCart.getTotalPrice());
        System.out.printf("Общая сумма всех товаров со скидкой: %s рублей%n", shoppingCart.getTotalPriceWithDiscount());
        System.out.printf("Сумма вегетарианских товаров без скидки: %s рублей", shoppingCart.getVegetarianTotalPrice());

    }
}
