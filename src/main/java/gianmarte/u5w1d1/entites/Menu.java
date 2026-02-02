package gianmarte.u5w1d1.entites;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Menu {
    private final List<Pizza> pizzaList;
    private final List<Drink> drinkList;
    private final List<Topping> toppingList;

    public Menu(List<Pizza> pizzaList, List<Drink> drinkList, List<Topping> toppingList) {
        this.pizzaList = pizzaList;
        this.drinkList = drinkList;
        this.toppingList = toppingList;
    }

    public void printMenu() {
        System.out.println("----------------- PIZZERIA MENU -----------------");
        System.out.println("### PIZZE ###");
        this.pizzaList.forEach(p -> System.out.println(p.getMenuLine()));

        System.out.println("\n### DRINKS ###");
        this.drinkList.forEach(d -> System.out.println(d.getMenuLine()));

        System.out.println("\n### TOPPINGS DISPONIBILI ###");
        this.toppingList.forEach(t -> System.out.println(t.getMenuLine()));
        System.out.println("-------------------------------------------------");
    }
}