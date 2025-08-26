package co.com.crediya;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Bean;
import org.springframework.r2dbc.connection.init.ConnectionFactoryInitializer;
import org.springframework.core.io.ClassPathResource;
import io.r2dbc.spi.ConnectionFactory;
import org.springframework.r2dbc.connection.init.ResourceDatabasePopulator;

@SpringBootApplication(scanBasePackages = "co.com.crediya")
@ConfigurationPropertiesScan
public class MainApplication {
    public static void main(String[] args) {


        SpringApplication.run(MainApplication.class, args);
    }

    @Bean
    ConnectionFactoryInitializer connectionFactory(ConnectionFactory connectionFactory) {
        ConnectionFactoryInitializer initializer = new ConnectionFactoryInitializer();
        initializer.setConnectionFactory(connectionFactory);
        initializer.setDatabasePopulator(new ResourceDatabasePopulator(new ClassPathResource("schema.sql")));
        return initializer;
    }

}
