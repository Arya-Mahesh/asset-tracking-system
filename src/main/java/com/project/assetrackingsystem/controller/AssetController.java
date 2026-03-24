package com.project.assetrackingsystem.controller;


import com.project.assetrackingsystem.Model.Asset;
import com.project.assetrackingsystem.service.AssetService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assets")
public class AssetController {

    private final AssetService service;

    public AssetController(AssetService service) {
        this.service = service;
    }

    @PostMapping
    public Asset create(@RequestBody Asset asset){
        return service.create(asset);
    }

    @GetMapping
    public List<Asset> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Asset getAssetById(@PathVariable Long id){
        return service.getAssetById(id);
    }

    @PatchMapping("/{id}")
    public Asset update(@PathVariable Long id, @RequestBody Asset asset){
        return service.update(id,asset);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "Asset deleted successfully";
    }

}
