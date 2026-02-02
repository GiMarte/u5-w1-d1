package gianmarte.u5w1d1.config;


import gianmarte.u5w1d1.entites.Drink;
import gianmarte.u5w1d1.entites.Menu;
import gianmarte.u5w1d1.entites.Pizza;
import gianmarte.u5w1d1.entites.Topping;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.util.List;

@Configuration
public class ConfigClass {

    @Bean
    public Topping toppingTomato() {
        return new Topping("Pomodoro", 0, 0);
    }

    @Bean
    public Topping toppingCheese() {
        return new Topping("Mozzarella", 0, 92);
    }

    @Bean
    public Topping toppingHam() {
        return new Topping("Prosciutto", 0.99, 35);
    }

    @Bean
    public Topping toppingOnions() {
        return new Topping("Cipolla", 0.69, 22);
    }

    @Bean
    @Scope("prototype") // Prototype perché potremmo volerne creare diverse istanze
    public Pizza pizzaMargherita() {
        Pizza p = new Pizza("Margherita", 4.99, 1104);
        return p;
    }

    @Bean
    public Pizza pizzaHawaiian() {
        Pizza p = new Pizza("Hawaiian", 4.99, 1104);
        p.addTopping(toppingHam());
        p.addTopping(new Topping("Ananas", 0.79, 24));
        return p;
    }

    @Bean
    public Pizza pizzaSalami() {
        Pizza p = new Pizza("Salami", 4.99, 1104);
        p.addTopping(new Topping("Salame", 0.99, 86));
        return p;
    }


    @Bean
    public Drink drinkWater() {
        return new Drink("Acqua", 1.29, 0);
    }

    @Bean
    public Drink drinkLemonade() {
        return new Drink("Limonata", 1.29, 128);
    }


    @Bean
    public Menu menu() {
        List<Pizza> pizzaList = List.of(pizzaMargherita(), pizzaHawaiian(), pizzaSalami());
        List<Drink> drinkList = List.of(drinkWater(), drinkLemonade());
        List<Topping> toppingList = List.of(toppingHam(), toppingOnions());

        return new Menu(pizzaList, drinkList, toppingList);
    }
}