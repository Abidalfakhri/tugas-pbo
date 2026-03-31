package edu.ecommerce;

import java.text.NumberFormat;
import java.util.Locale;

public class MainApp {
    public static void main(String[] args) {

        NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));

        Order order = new Order("001", "Abid");

        Order.OrderItem[] items = {
            order.new OrderItem("Laptop", 10000000, 1),
            order.new OrderItem("Mouse", 200000, 2),
            order.new OrderItem("Keyboard", 500000, 1)
        };

        order.hitungTotal(items);

        System.out.println("Order ID : " + order.getOrderId());
        System.out.println("Customer : " + order.getCustomerName());

        System.out.println("Rincian Order:");
        for (Order.OrderItem item : items) {
            System.out.printf("%-10s | Rp %s\n",
                    item.getProductName(),
                    nf.format(item.getSubtotal()));
        }

        System.out.printf("Total      | Rp %s\n",
                nf.format(order.hitungTotal(items)));
    }
}