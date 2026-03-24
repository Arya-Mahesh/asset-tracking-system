package com.project.assetrackingsystem.repository;

import com.project.assetrackingsystem.Model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssetRepository extends JpaRepository<Asset,Long> {
    List<Asset> findByIsDeletedFalse();
}
