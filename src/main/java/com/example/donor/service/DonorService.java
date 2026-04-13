package com.example.donor.service;

import com.example.donor.model.Donor;
import org.springframework.stereotype.Service;

import java.util.HashMap;   // ✅ REQUIRED
import java.util.Map;       // ✅ REQUIRED

@Service
public class DonorService {

    private Map<String, Donor> donorMap = new HashMap<>();

    // Validate donor details (for registration)
    public boolean validateDonor(Donor donor) {

        if (donor.getName() == null || donor.getName().isEmpty())
            return false;

        if (donor.getAge() < 18)
            return false;

        if (donor.getBloodGroup() == null || donor.getBloodGroup().isEmpty())
            return false;

        if (donor.getUsername() == null || donor.getUsername().isEmpty())
            return false;

        if (donor.getPassword() == null || donor.getPassword().isEmpty())
            return false;

        return true;
    }

    // Save donor
    public void registerDonor(Donor donor) {
        donorMap.put(donor.getUsername(), donor);
    }

    // Validate login
    public boolean validateLogin(String username, String password) {
        Donor donor = donorMap.get(username);
        return donor != null && donor.getPassword().equals(password);
    }

    // Get donor details
    public Donor getDonor(String username) {
        return donorMap.get(username);
    }
}