package kg.attractor.java;

import kg.attractor.java.lesson.MovieCollection;
import kg.attractor.java.homework.RestaurantOrders;

public class Main {

    public static void main(String[] args) {

        // это для занятия
        var movieCollection = MovieCollection.readFromJson();

        // это для домашки
        // выберите любое количество заказов, какое вам нравится.

        //var orders = RestaurantOrders.read("orders_100.json").getOrders();
        //var orders = RestaurantOrders.read("orders_1000.json").getOrders();
        //var orders = RestaurantOrders.read("orders_10_000.json").getOrders();

        // протестировать ваши методы вы можете как раз в этом файле (или в любом другом, в котором вам будет удобно)

        var restaurantOrders = RestaurantOrders.read("orders_100.json");
        var orders = restaurantOrders.getOrders();

        System.out.println("Orders count: " + orders.size());
        System.out.println("Total sum: " + restaurantOrders.getTotalSumOfAllOrders(orders));
        System.out.println("Top 3 orders:");
        restaurantOrders.printOrders(restaurantOrders.getTopOrders(orders, 3));
        System.out.println("Top customer: " + restaurantOrders.getTopCustomerName(orders));
        System.out.println("Lowest customer: " + restaurantOrders.getLowestCustomerName(orders));
        System.out.println("Sold items: " + restaurantOrders.getSoldItemsCount(orders));
        System.out.println("Unique emails: " + restaurantOrders.getSortedUniqueEmails(orders).size());
    }
}
