package com.proptrust.controller;

import com.proptrust.dto.PropertyResponseDto;
import com.proptrust.service.FavouriteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/favourites")
public class FavouriteController {

    private final FavouriteService favouriteService;

    public FavouriteController(FavouriteService favouriteService) {
        this.favouriteService = favouriteService;
    }

    @PostMapping("/{propertyId}")
    public ResponseEntity<Map<String, Object>> addFavourite(@PathVariable Long propertyId) {
        favouriteService.addFavourite(propertyId);
        return ResponseEntity.ok(Map.of("message", "Property added to saved favourites", "saved", true));
    }

    @DeleteMapping("/{propertyId}")
    public ResponseEntity<Map<String, Object>> removeFavourite(@PathVariable Long propertyId) {
        favouriteService.removeFavourite(propertyId);
        return ResponseEntity.ok(Map.of("message", "Property removed from saved favourites", "saved", false));
    }

    @GetMapping
    public ResponseEntity<List<PropertyResponseDto>> getUserFavourites() {
        return ResponseEntity.ok(favouriteService.getUserFavourites());
    }

    @GetMapping("/{propertyId}/check")
    public ResponseEntity<Map<String, Boolean>> isFavourite(@PathVariable Long propertyId) {
        boolean fav = favouriteService.isFavourite(propertyId);
        return ResponseEntity.ok(Map.of("isFavourite", fav));
    }
}
