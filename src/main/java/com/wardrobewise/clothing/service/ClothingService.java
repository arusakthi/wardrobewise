
package com.wardrobewise.clothing.service;

import com.wardrobewise.clothing.dto.AddClothingRequest;
import com.wardrobewise.clothing.entity.Clothing;
import com.wardrobewise.clothing.repository.ClothingRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class ClothingService {

    private final ClothingRepository clothingRepository;
    private final ImageUploadService imageUploadService;

    public ClothingService(
            ClothingRepository clothingRepository,
            ImageUploadService imageUploadService) {

        this.clothingRepository = clothingRepository;
        this.imageUploadService = imageUploadService;
    }

    public Clothing addClothing(
            AddClothingRequest request,
            MultipartFile image) throws IOException {

        String imageUrl = imageUploadService.uploadImage(image);

        Clothing clothing = new Clothing();

        clothing.setName(request.getName());
        clothing.setCategory(request.getCategory());
        clothing.setColor(request.getColor());
        clothing.setOccasion(request.getOccasion());
        clothing.setSeason(request.getSeason());
        clothing.setImageUrl(imageUrl);

        return clothingRepository.save(clothing);
    }
}
