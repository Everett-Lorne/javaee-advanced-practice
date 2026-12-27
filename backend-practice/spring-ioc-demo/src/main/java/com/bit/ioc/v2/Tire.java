package com.bit.ioc.v2;

public class Tire {
    private int size;
    public Tire(int size, String color) {
        this.size = size;
        System.out.println("tire init...，size：" + size);
    }
}
