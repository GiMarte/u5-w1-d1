package gianmarte.u5w1d1;

import gianmarte.u5w1d1.config.ConfigClass;
import gianmarte.u5w1d1.entites.Menu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class U5W1D1Application {

    public static void main(String[] args) {
        SpringApplication.run(U5W1D1Application.class, args);
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(ConfigClass.class);


        Menu menu = (Menu) ctx.getBean("menu");
        menu.printMenu();
    }
}