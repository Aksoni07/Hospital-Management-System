package com.hospital.management.service;

import com.hospital.management.models.SupportStaff;
import com.hospital.management.repository.SupportStaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupportStaffService {

    @Autowired
    private SupportStaffRepository supportStaffRepository;

    public List<SupportStaff> getAllStaff() {
        return supportStaffRepository.findAll();
    }

    public SupportStaff saveStaff(SupportStaff staff) {
        return supportStaffRepository.save(staff);
    }

    public SupportStaff getStaffById(Long id) {
        return supportStaffRepository.findById(id).orElse(null);
    }

    public void deleteStaff(Long id) {
        supportStaffRepository.deleteById(id);
    }
}
