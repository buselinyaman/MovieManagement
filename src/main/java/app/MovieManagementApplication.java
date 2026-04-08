package app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {
        "controller",
        "service",
        "exception",
        "app"
})
@EntityScan(basePackages = {
        "model"
})
@EnableJpaRepositories(basePackages = {
        "repository"
})
public class MovieManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(MovieManagementApplication.class, args);
    }
}