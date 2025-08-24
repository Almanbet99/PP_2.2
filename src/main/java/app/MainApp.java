package app;

import app.config.AppConfig;
import app.model.AnimalsCage;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        AnimalsCage cage = context.getBean(AnimalsCage.class);

        cage.makeAnimalSound();
        cage.makeAnimalSound();

        context.close();
    }
}

