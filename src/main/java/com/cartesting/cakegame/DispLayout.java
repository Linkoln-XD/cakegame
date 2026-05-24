package com.cartesting.cakegame;

// Это перечисление можно удалить, оно уже не нужно
public enum DispLayout {
    HEIGHT(550),
    WIDTH(900);

    private final int v;

    DispLayout(int v) {this.v = v;}

    public int getValue() {return v;}
}
