package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.nt.entity.Profile;
import com.nt.entity.User;
import com.nt.repository.ProfileRepository;
import com.nt.repository.UserRepository;
import com.nt.service.CloudinaryService;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173", "http://localhost:5174"})
public class ProfileController {

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CloudinaryService cloudinaryService;

    @PostMapping("/save")
    public ResponseEntity<?> saveProfile(@RequestParam("userId") Long userId,
                                         @RequestParam("name") String name,
                                         @RequestParam("age") Integer age,
                                         @RequestParam(value = "photo", required = false) MultipartFile photo) {

        // 1. User check
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return ResponseEntity.badRequest().body("User not found");
        }

        
        String photoPath = null;
        if (photo != null && !photo.isEmpty()) {
            try {
                photoPath = cloudinaryService.uploadPhoto(photo);
            } catch (Exception e) {
                return ResponseEntity.badRequest().body("Photo upload failed");
            }
        }

        // 3. Check existing profile
        Profile existingProfile = profileRepository.findByUserId(userId);

        if (existingProfile != null) {
            // update case
            existingProfile.setName(name);
            existingProfile.setAge(age);

            if (photoPath != null && !photoPath.isEmpty()) {
                existingProfile.setPhotoPath(photoPath);
            }

            Profile updatedProfile = profileRepository.save(existingProfile);
            return ResponseEntity.ok(updatedProfile);

        } else {
            // create case
            Profile profile = new Profile(null, name, age, photoPath, user);
            Profile savedProfile = profileRepository.save(profile);
            return ResponseEntity.ok(savedProfile);
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getProfile(@PathVariable Long userId) {
        Profile profile = profileRepository.findByUserId(userId);

        if (profile == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(profile);
    }
}
