
package com.wardrobewise.clothing.controller;

import com.wardrobewise.clothing.dto.AddClothingRequest;
import com.wardrobewise.clothing.entity.Clothing;
import com.wardrobewise.clothing.service.ClothingService;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/clothing")
public class ClothingController {

    private final ClothingService clothingService;

    public ClothingController(ClothingService clothingService) {
        this.clothingService = clothingService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Clothing> addClothing(
            @RequestParam("name") String name,
            @RequestParam("category") String category,
            @RequestParam("color") String color,
            @RequestParam(value = "occasion", required = false) String occasion,
            @RequestParam(value = "season", required = false) String season,
            @RequestParam("image") MultipartFile image
    ) throws IOException {

        AddClothingRequest request = new AddClothingRequest();

        request.setName(name);
        request.setCategory(category);
        request.setColor(color);
        request.setOccasion(occasion);
        request.setSeason(season);

        Clothing clothing = clothingService.addClothing(request, image);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clothing);
    }
}
