package kg.attractor.java.homework;

import com.google.gson.Gson;

import kg.attractor.java.homework.domain.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import kg.attractor.java.homework.domain.Item;

public class RestaurantOrders {
    // Этот блок кода менять нельзя! НАЧАЛО!
    private List<Order> orders;

    private RestaurantOrders(String fileName) {
        var filePath = Path.of("data", fileName);
        Gson gson = new Gson();
        try {
            orders = List.of(gson.fromJson(Files.readString(filePath), Order[].class));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static RestaurantOrders read(String fileName) {
        var ro = new RestaurantOrders(fileName);
        ro.getOrders().forEach(Order::calculateTotal);
        return ro;
    }

    public List<Order> getOrders() {
        return orders;
    }
    // Этот блок кода менять нельзя! КОНЕЦ!

    //----------------------------------------------------------------------
    //------   Реализация ваших методов должна быть ниже этой линии   ------
    //----------------------------------------------------------------------

    public void printOrders(List<Order> orderList) {
        for (Order order : orderList) {
            System.out.println(
                    order.getCustomer().getFullName()
                            + " | total=" + order.getTotal()
                            + " | homeDelivery=" + order.isHomeDelivery()
            );
        }
    }

    public List<Order> getTopOrders(List<Order> orderList, int n) {
        return orderList.stream()
                .sorted(Comparator.comparingDouble(Order::getTotal).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    public List<Order> getBottomOrders(List<Order> orderList, int n) {
        return orderList.stream()
                .sorted(Comparator.comparingDouble(Order::getTotal))
                .limit(n)
                .collect(Collectors.toList());
    }

    public List<Order> getHomeDeliveryOrders(List<Order> orderList) {
        return orderList.stream()
                .filter(Order::isHomeDelivery)
                .collect(Collectors.toList());
    }

    public Order getMostProfitableHomeDeliveryOrder(List<Order> orderList) {
        return orderList.stream()
                .filter(Order::isHomeDelivery)
                .max(Comparator.comparingDouble(Order::getTotal))
                .orElse(null);
    }

    public Order getLeastProfitableHomeDeliveryOrder(List<Order> orderList) {
        return orderList.stream()
                .filter(Order::isHomeDelivery)
                .min(Comparator.comparingDouble(Order::getTotal))
                .orElse(null);
    }


    public List<Order> getOrdersBetweenTotals(List<Order> orderList, double minOrderTotal, double maxOrderTotal) {
        return orderList.stream()
                .filter(order -> order.getTotal() > minOrderTotal && order.getTotal() < maxOrderTotal)
                .collect(Collectors.toList());
    }


    public double getTotalSumOfAllOrders(List<Order> orderList) {
        return orderList.stream()
                .mapToDouble(Order::getTotal)
                .sum();
    }

    public Set<String> getSortedUniqueEmails(List<Order> orderList) {
        return orderList.stream()
                .map(order -> order.getCustomer().getEmail())
                .collect(Collectors.toCollection(TreeSet::new));
    }


    public Map<String, List<Order>> getOrdersGroupedByCustomerName(List<Order> orderList) {
        return orderList.stream()
                .collect(Collectors.groupingBy(order -> order.getCustomer().getFullName()));
    }

    public Map<String, Double> getTotalSumByCustomerName(List<Order> orderList) {
        return orderList.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getCustomer().getFullName(),
                        Collectors.summingDouble(Order::getTotal)
                ));
    }

    public String getTopCustomerName(List<Order> orderList) {
        Map<String, Double> totals = getTotalSumByCustomerName(orderList);
        return totals.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public String getLowestCustomerName(List<Order> orderList) {
        Map<String, Double> totals = getTotalSumByCustomerName(orderList);
        return totals.entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public Map<String, Integer> getSoldItemsCount(List<Order> orderList) {
        return orderList.stream()
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.groupingBy(
                        Item::getName,
                        Collectors.summingInt(Item::getAmount)
                ));
    }


    // Наполните этот класс решением домашнего задания.
    // Вам необходимо создать все необходимые методы
    // для решения заданий из домашки :)
    // вы можете добавлять все необходимые imports
    //
}
