package com.project.assetrackingsystem.Model;

import jakarta.persistence.*;

@Entity
public class Asset {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false)
    private String assetName;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false,unique = true)
    private String assetTag;

    @Column(nullable = false,unique = true)
    private String serialNumber;

    @Column(nullable = false)
    private String status;
    private boolean isDeleted = false;


    public Asset(){
    }

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public String getAssetName(){
        return assetName;
    }
    public void setAssetName(String assetName){
        this.assetName = assetName;
    }
    public String getBrand(){
        return brand;
    }
    public void setBrand(String brand){
        this.brand = brand;
    }

    public String getAssetTag() {
        return assetTag;
    }

    public void setAssetTag(String assetTag) {
        this.assetTag = assetTag;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }
    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
