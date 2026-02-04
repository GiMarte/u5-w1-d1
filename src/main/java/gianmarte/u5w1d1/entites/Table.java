package gianmarte.u5w1d1.entites;

import gianmarte.u5w1d1.enums.TableStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class Table {

    private int number;
    private int maxCovers;
    private TableStatus status;
    private double coverCharge;

    public void print() {
        System.out.println("Tavolo " + number + " (" + maxCovers + " posti) Stato:" + status + "Costo del coperto => " + coverCharge);
    }
}