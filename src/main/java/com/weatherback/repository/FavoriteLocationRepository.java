package com.weatherback.repository;

import com.weatherback.model.FavoriteLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FavoriteLocationRepository extends JpaRepository<FavoriteLocation, Long> {
    List<FavoriteLocation> findByCityNameContainingIgnoreCase(String cityName);
}

