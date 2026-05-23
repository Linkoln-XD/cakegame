package com.cartesting.cakegame;

public enum DispLayout {
    HEIGHT(550),
    WIDTH(900);

    private final int v;

    DispLayout(int v) {this.v = v;}

    public int getValue() {return v;}
}
