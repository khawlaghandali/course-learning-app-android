package com.example.finalproject.Domain;

public class CoursesDomain {
    private String title;
    private Double price;
    private String picPath;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getPicPath() {
        return picPath;
    }

    public void setPicPath(String picPath) {
        this.picPath = picPath;
    }

    public CoursesDomain(String title, Double price, String picPath) {
        this.title = title;
        this.price = price;
        this.picPath = picPath;
    }
}
