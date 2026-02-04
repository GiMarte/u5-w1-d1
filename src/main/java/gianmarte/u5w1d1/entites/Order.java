package gianmarte.u5w1d1.entites;

import gianmarte.u5w1d1.enums.OrderStatus;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@PropertySource("application.properties")
public class Order {

    private int orderNumber;
    private Table table;
    private OrderStatus orderStatus;
    private int numCovers;
    private LocalTime acquisitionTime;
    private List<MenuItem> orderedItems;

    @Value("${seat.price}")
    private double seatPrice;

    public Order(int numCovers, Table table) {
        this.table = table;
        this.numCovers = numCovers;
        this.orderNumber = new Random().nextInt(1000, 100000);
        this.orderStatus = OrderStatus.IN_PROGRESS;
        this.acquisitionTime = LocalTime.now();
        this.orderedItems = new ArrayList<>();
    }




    public void addItem(MenuItem item) {
        this.orderedItems.add(item);
    }

    public double getTotal() {
        double foodTotal = orderedItems.stream()
                                       .mapToDouble(MenuItem::getPrice)
                                       .sum();
        double coverTotal = numCovers * seatPrice;
        return foodTotal + coverTotal;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderNumber=" + orderNumber +
                ", table=" + table.getNumber() +
                ", status=" + orderStatus +
                ", covers=" + numCovers +
                ", acquisitionTime=" + acquisitionTime +
                ", totalCost=" + getTotal() +
                '}';
    }
}