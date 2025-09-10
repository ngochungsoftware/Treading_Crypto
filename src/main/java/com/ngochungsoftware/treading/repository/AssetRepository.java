package com.ngochungsoftware.treading.repository;

import com.ngochungsoftware.treading.modal.Asset;
import com.ngochungsoftware.treading.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssetRepository extends JpaRepository<Asset, Long> {

    List<Asset> findByUserId(Long userId);

    Asset findByUserIdAndCoinId(Long userId, String coinId);

    Long user(User user);

}
