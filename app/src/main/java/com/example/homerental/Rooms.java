package com.example.homerental;

public class Rooms {
    private  String rent;
    private String name;
    private  String address;
    private  String contract ;
    int image;
    int image1;

    public Rooms(String rent, String name, String address, String contract, int image, int image1) {
        this.rent = rent;
        this.name = name;
        this.address = address;
        this.contract = contract;
        this.image = image;
        this.image1 = image1;
    }


    public Rooms(int rent, String bhairavnathHostel, String contract) {
    }


    public int getImage1() {
        return image1;
    }

    public void setImage1(int image1) {
        this.image1 = image1;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContract() {
        return contract;
    }

    public void setContract(String contract) {
        this.contract = contract;
    }

    public String getRent() {
        return rent;
    }

    public void setRent(int rent) {
        this.rent = String.valueOf(rent);
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

   }