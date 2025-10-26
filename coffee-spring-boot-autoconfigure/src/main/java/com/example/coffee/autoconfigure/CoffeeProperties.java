package com.example.coffee.autoconfigure;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "coffee")
public class CoffeeProperties {
    public enum Type { DRIP, ESPRESSO }

    private boolean enabled = true;
    private Type type = Type.DRIP;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }
}
