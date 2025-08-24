package app.config;

import app.model.AnimalsCage;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"app.model", "app.config"})
public class AppConfig {
    public static class Application {

        public static void main(String[] args) {
            ApplicationContext applicationContext =
                    new AnnotationConfigApplicationContext(AppConfig.class);
            for (int i = 0; i < 5; i++) {
                AnimalsCage bean =
                        applicationContext.getBean(AnimalsCage.class);
                bean.whatAnimalSay();
            }
        }

    }
}
