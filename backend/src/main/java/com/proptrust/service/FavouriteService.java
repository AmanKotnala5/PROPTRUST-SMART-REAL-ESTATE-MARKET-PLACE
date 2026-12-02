package com.proptrust.service;

import com.proptrust.dto.PropertyResponseDto;

import java.util.List;

public interface FavouriteService {
    void addFavourite(Long propertyId);
    void removeFavourite(Long propertyId);
    List<PropertyResponseDto> getUserFavourites();
    boolean isFavourite(Long propertyId);
}
