package gianmarte.u5w1d1;

import gianmarte.u5w1d1.entites.Menu;
import gianmarte.u5w1d1.entites.Order;
import gianmarte.u5w1d1.entites.Pizza;
import gianmarte.u5w1d1.entites.Table;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class OrderRunner implements CommandLineRunner {

@Override public void run(String... args)throws Exception {

        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(U5W1D1Application.class);
        try {
            Menu m = (Menu) ctx.getBean("menu");
            m.printMenu();

            Table t1 = (Table) ctx.getBean("table1");

            Order o1 = new Order(4,t1);

            o1.addItem(ctx.getBean("pizzaMargherita", Pizza.class));
            o1.addItem(ctx.getBean("pizzaHawaiian", Pizza.class));
            o1.addItem(ctx.getBean("pizzaSalami", Pizza.class));

            System.out.println("table 1 details: ");
            System.out.println(o1);
            System.out.printf("Bill table 1:");
            System.out.println(o1.getTotal());
        } catch (Exception  ex){
            System.err.println(ex);
        }
    }
}
