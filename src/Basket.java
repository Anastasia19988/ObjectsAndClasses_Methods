public class Basket {
private final String name;
private final double price;
private final double quantity;
    private static double totalPriceAllProducts = 0; // стоимость всех товаров во всех корзинах
    private static double totalQuantityAllProducts = 0; // количество товаров во всех корзинах
    private static double count = 0; // количество корзин


public Basket (String name, double price, double quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        count = count +1;
        totalPriceAllProducts = totalPriceAllProducts + price * quantity;
        totalQuantityAllProducts = totalQuantityAllProducts + quantity;
}
public static double getCount() {
        return count;
}
public static double getTotalPriceAllProducts() {
        return totalPriceAllProducts;
}
public static double getTotalQuantityAllProducts() {
        return totalQuantityAllProducts;
}
public static double getAveragePriceOfProducts() {
        if (totalPriceAllProducts == 0) {
            return 0;
        }
return totalPriceAllProducts / totalQuantityAllProducts; // средняя цена товара во всех корзинах
    }
public static double getAveragePriceOfBasket() {
        if (count == 0) {
            return 0;
        }
return totalPriceAllProducts / count;
    }
}