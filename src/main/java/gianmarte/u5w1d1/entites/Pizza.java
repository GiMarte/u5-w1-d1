package gianmarte.u5w1d1.entites;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Pizza extends MenuItem {

    private final List<Topping> toppings = new ArrayList<>();
    public Pizza(String name, double price, int calories) {
        super(name, price, calories);
    }

    public void addTopping(Topping topping) {
        this.toppings.add(topping);

        this.setPrice(this.getPrice() + topping.getPrice());
        this.setCalories(this.getCalories() + topping.getCalories());
    }

    @Override
    public String getMenuLine() {
    return "Pizza" + super.getName() + " (Toppings: " + getToppings().size() + ") - " + this.getPrice() + "€ - " + this.getCalories() + "Kcal";
    }
}
