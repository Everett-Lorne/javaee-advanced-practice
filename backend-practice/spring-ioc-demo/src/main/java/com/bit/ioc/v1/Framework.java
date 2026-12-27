package com.bit.ioc.v1;

public class Framework {
    private Bottom bottom;
    public Framework(int size) {
        this.bottom = new Bottom(size);
        System.out.println("Framework inin...");
    }
}
