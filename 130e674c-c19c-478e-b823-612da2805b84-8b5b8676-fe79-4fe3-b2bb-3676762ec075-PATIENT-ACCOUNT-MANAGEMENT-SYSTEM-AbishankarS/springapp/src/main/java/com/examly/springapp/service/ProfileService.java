package com.examly.springapp.service;

import com.examly.springapp.model.Profile;

import java.util.List;

public interface ProfileService {
    Profile addProfile(Profile profile);
    List<Profile> getAllProfiles();
    Profile getProfileById(Long id);
    Profile updateProfile(Long id, Profile profile);
    List<Profile> getProfilesByName(String firstName);
    List<Profile> getProfilesByNameAndAddress(String firstName, String address);
}
