package com.example.coffee.autoconfigure;

public class DripCoffeeMachine implements CoffeeMachine{
    @Override
    public String brew() {
        return "brewing with drip coffee machine";
    }
}
