
package com.wardrobewise.clothing.service;

import com.wardrobewise.clothing.dto.AddClothingRequest;
import com.wardrobewise.clothing.entity.Clothing;
import com.wardrobewise.clothing.repository.ClothingRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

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

    public List<Clothing> getAllClothing() {
        return clothingRepository.findAll();
    }

    public Clothing getClothingById(Long id) {
        return clothingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Clothing not found with ID: " + id));
    }
    public void deleteClothing(Long id) {

    Clothing clothing = clothingRepository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException(
                            "Clothing not found with ID: " + id));

    clothingRepository.delete(clothing);
    }
    public Clothing updateClothing(Long id, AddClothingRequest request) {

    Clothing clothing = clothingRepository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException(
                            "Clothing not found with ID: " + id));

    clothing.setName(request.getName());
    clothing.setCategory(request.getCategory());
    clothing.setColor(request.getColor());
    clothing.setOccasion(request.getOccasion());
    clothing.setSeason(request.getSeason());

    return clothingRepository.save(clothing);
}

}
