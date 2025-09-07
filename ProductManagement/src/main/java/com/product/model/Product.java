package com.product.model;

import jakarta.persistence.*;

@Entity
public class Product {
    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int id;
    @Column
    private String name;
    @Lob
    @Column
    private byte[] imageData;
    @Column
    private  String imageName;
    @Column
    private  String imageType;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public byte[] getImageData() {
        return imageData;
    }

    public void setImageData(byte[] imageData) {
        this.imageData = imageData;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public String getImageType() {
        return imageType;
    }

    public void setImageType(String imageType) {
        this.imageType = imageType;
    }

    public Product(int id, String name, byte[] imageData, String imageName, String imageType) {
        this.id = id;
        this.name = name;
        this.imageData = imageData;
        this.imageName = imageName;
        this.imageType = imageType;
    }

    public Product(){

    }
}
