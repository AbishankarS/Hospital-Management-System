package com.examly.springapp.service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private ProfileRepo profileRepo;

    @Override
    public Profile addProfile(Profile profile) {
        return profileRepo.save(profile);
    }

    @Override
    public List<Profile> getAllProfiles() {
        return profileRepo.findAll();
    }

    @Override
    public Profile getProfileById(Long id) {
        return profileRepo.findById(id).orElseThrow(() -> new RuntimeException("Profile not found"));
    }

    @Override
    public Profile updateProfile(Long id, Profile profile) {
        Profile existing = getProfileById(id);
        existing.setFirstName(profile.getFirstName());
        existing.setLastName(profile.getLastName());
        existing.setAddress(profile.getAddress());
        existing.setDob(profile.getDob());
        existing.setGender(profile.getGender());
        return profileRepo.save(existing);
    }

    @Override
    public List<Profile> getProfilesByName(String firstName) {
        return profileRepo.findAll().stream()
                .filter(p -> p.getFirstName().equalsIgnoreCase(firstName))
                .toList();
    }

    @Override
    public List<Profile> getProfilesByNameAndAddress(String firstName, String address) {
        return profileRepo.findAll().stream()
                .filter(p -> p.getFirstName().equalsIgnoreCase(firstName) && p.getAddress().equalsIgnoreCase(address))
                .toList();
    }
}
