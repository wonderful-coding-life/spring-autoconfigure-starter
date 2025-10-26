package com.example.coffee.autoconfigure;

public class EspressoCoffeeMachine implements CoffeeMachine{
    @Override
    public String brew() {
        return "brewing with espresso coffee machine";
    }
}
