package gianmarte.u5w1d1.entites;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public abstract class MenuItem {
        private String name;
        private double price;
        private int calories;

        public String getMenuLine() {
            return this.name + " - Prezzo: " + this.price + "€ - Calorie: " + this.calories;
        };
}
