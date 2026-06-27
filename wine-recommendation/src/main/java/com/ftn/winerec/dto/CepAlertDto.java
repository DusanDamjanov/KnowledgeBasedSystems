package com.ftn.winerec.dto;

public class CepAlertDto {
    private String wineName;
    private String shopName;
    private double oldPrice;
    private double newPrice;
    private int dropPercent;
    private String message;

    public CepAlertDto(String wineName, String shopName, double oldPrice,
                       double newPrice, int dropPercent, String message) {
        this.wineName = wineName;
        this.shopName = shopName;
        this.oldPrice = oldPrice;
        this.newPrice = newPrice;
        this.dropPercent = dropPercent;
        this.message = message;
    }

    public String getWineName() { return wineName; }
    public String getShopName() { return shopName; }
    public double getOldPrice() { return oldPrice; }
    public double getNewPrice() { return newPrice; }
    public int getDropPercent() { return dropPercent; }
    public String getMessage() { return message; }
}
