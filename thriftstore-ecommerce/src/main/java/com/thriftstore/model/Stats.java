package com.thriftstore.model;

public class Stats {
    private int productCount;
    private int userCount;
    private int orderCount;

    public Stats(int productCount, int userCount, int orderCount) {
        this.productCount = productCount;
        this.userCount = userCount;
        this.orderCount = orderCount;
    }

    public int getProductCount() { return productCount; }
    public int getUserCount() { return userCount; }
    public int getOrderCount() { return orderCount; }
}
