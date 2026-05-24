package com.cartesting.cakegame;

public class Cake {

    private final CakeType cakeType;

    Cake(CakeType cakeType) {this.cakeType = cakeType;}

    public CakeType getCakeType() {
        return cakeType;
    }

    @Override
    public String toString(){
        return this.cakeType.toString();
    }
}
