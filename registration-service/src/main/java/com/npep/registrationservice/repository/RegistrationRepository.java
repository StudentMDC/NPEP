package com.npep.registrationservice.repository;

import com.npep.registrationservice.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository extends JpaRepository<Registration, Integer> {
}
