package com.mpt.journal.model;

public class ShopModel {

    private int Id;
    private String Name;
    private String Address;
    private String ShopType;

    public ShopModel(int id, String name, String address, String shopType){
        Id = id;
        Name = name;
        Address = address;
        ShopType = shopType;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public String getShopType() {
        return ShopType;
    }

    public void setShopType(String shopType) {
        ShopType = shopType;
    }
}
