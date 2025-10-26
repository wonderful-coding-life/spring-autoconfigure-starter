package com.example.coffee.autoconfigure;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(CoffeeProperties.class)
@ConditionalOnProperty(prefix = "coffee", name = "enabled", havingValue = "true", matchIfMissing = true)
public class CoffeeAutoConfiguration {
    @Bean
    @ConditionalOnMissingBean(CoffeeMachine.class)
    public CoffeeMachine coffeeMachine(CoffeeProperties coffeeProperties) {
        if (coffeeProperties.getType() == CoffeeProperties.Type.ESPRESSO) {
            return new EspressoCoffeeMachine();
        }
        return new DripCoffeeMachine();
    }
}
