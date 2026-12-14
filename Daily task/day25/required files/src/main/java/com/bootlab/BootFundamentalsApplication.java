package com.bootlab;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableConfigurationProperties(AppSettingsProperties.class)
public class BootFundamentalsApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext ctx = SpringApplication.run(BootFundamentalsApplication.class, args);
        if (Boolean.parseBoolean(System.getProperty("app.exitAfterRun", "false"))) {
            SpringApplication.exit(ctx, () -> 0);
        }
    }

    @Bean
    CommandLineRunner logSettings(AppSettingsProperties props) {
        return args -> System.out.printf(
                "BOUND_SETTINGS -> environmentName=%s | supportEmail=%s | maxBatchSize=%d%n",
                props.environmentName(), props.supportEmail(), props.maxBatchSize()
        );
    }
}
