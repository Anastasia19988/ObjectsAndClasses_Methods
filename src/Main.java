public class Main {
    public static void main(String[] args) {
        Basket product = new Basket("молоко", 89, 1);
        Basket product1 = new Basket("шоколад", 109, 2);
        Basket product2 = new Basket("кофе", 289, 1);

        System.out.println("Количество корзин " + Basket.getCount() );
        System.out.println("Стоимость продуктов во всех корзинах: " + Basket.getTotalPriceAllProducts());
        System.out.println("Количество продуктов во всех корзинах: " + Basket.getTotalQuantityAllProducts());
        System.out.println("Средняя цена товара во всех корзинах: " + Basket.getAveragePriceOfProducts());
        System.out.println("Средняя стоимость корзины: " + Basket.getAveragePriceOfBasket());
    }
}