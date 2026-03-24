package com.project.assetrackingsystem.service;

import com.project.assetrackingsystem.Model.Asset;
import com.project.assetrackingsystem.repository.AssetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetService {

    private final AssetRepository repo;

    public AssetService(AssetRepository repo) {
        this.repo = repo;
    }

    public Asset create(Asset asset){
        return repo.save(asset);
    }

    public List<Asset> getAll() {
        return repo.findByIsDeletedFalse();
    }

    public Asset getAssetById(Long id) {
        return repo.findById(id).filter(asset -> !asset.isDeleted()).orElseThrow(()-> new RuntimeException("Not Found"));
    }

    public Asset update(Long id,Asset updated){
        Asset asset = getAssetById(id);

        if(updated.getAssetName() != null){
            asset.setAssetName(updated.getAssetName());
        }

        if(updated.getBrand() != null){
            asset.setBrand(updated.getBrand());
        }

        if(updated.getAssetTag() != null){
            asset.setAssetTag(updated.getAssetTag());
        }

        if(updated.getSerialNumber() != null){
            asset.setSerialNumber(updated.getSerialNumber());
        }
        if(updated.getStatus() != null){
            asset.setStatus(updated.getStatus());
        }

        return repo.save(asset);
    }

    public void delete(Long id){
        Asset asset = getAssetById(id);
        asset.setDeleted(true);
        repo.save(asset);
    }
}
