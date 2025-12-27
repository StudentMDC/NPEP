package com.npep.registrationservice.service;

import com.npep.registrationservice.model.Registration;
import com.npep.registrationservice.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistrationService {
    @Autowired
    RegistrationRepository registrationRepository;
    public Registration addRegistration (Registration registration) {
        return registrationRepository.save(registration);
    }
    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }
    public void deleteRegitration(Integer id) {
        registrationRepository.deleteById(id);
    }

    public List<Registration> getUserRegistrations(Integer userId) {
        return registrationRepository.findByUserId(userId);
    }
}
