package com.weatherback.service;

import com.weatherback.model.FavoriteLocation;
import com.weatherback.repository.FavoriteLocationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class FavoriteLocationService {

    private final FavoriteLocationRepository repository;

    public FavoriteLocationService(FavoriteLocationRepository repository) {
        this.repository = repository;
    }

    public FavoriteLocation addFavorite(FavoriteLocation location) {
        return repository.save(location);
    }

    public List<FavoriteLocation> getAllFavorites() {
        return repository.findAll();
    }

    public Optional<FavoriteLocation> getById(Long id) {
        return repository.findById(id);
    }

    public FavoriteLocation updateFavorite(Long id, FavoriteLocation updated) {
        return repository.findById(id).map(existing -> {
            existing.setCityName(updated.getCityName() != null ? updated.getCityName() : existing.getCityName());
            existing.setCountry(updated.getCountry() != null ? updated.getCountry() : existing.getCountry());
            existing.setLatitude(updated.getLatitude() != null ? updated.getLatitude() : existing.getLatitude());
            existing.setLongitude(updated.getLongitude() != null ? updated.getLongitude() : existing.getLongitude());
            return repository.save(existing);
        }).orElseGet(() -> {
            // if not found, save the incoming as new (optional behavior)
            updated.setId(null);
            return repository.save(updated);
        });
    }

    public void deleteFavorite(Long id) {
        repository.deleteById(id);
    }

    public List<FavoriteLocation> searchByCity(String q) {
        return repository.findByCityNameContainingIgnoreCase(q);
    }
}

