package com.weatherback.controller;


import com.weatherback.model.FavoriteLocation;
import com.weatherback.service.FavoriteLocationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/favorites")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"}) // adjust for your frontend port
public class FavoriteLocationController {

    private final FavoriteLocationService service;

    public FavoriteLocationController(FavoriteLocationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<FavoriteLocation> addFavorite(@RequestBody FavoriteLocation fav) {
        FavoriteLocation saved = service.addFavorite(fav);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<FavoriteLocation> getAll() {
        return service.getAllFavorites();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FavoriteLocation> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<FavoriteLocation> update(@PathVariable Long id, @RequestBody FavoriteLocation fav) {
        FavoriteLocation updated = service.updateFavorite(id, fav);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteFavorite(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<FavoriteLocation> search(@RequestParam("q") String q) {
        return service.searchByCity(q);
    }
}
