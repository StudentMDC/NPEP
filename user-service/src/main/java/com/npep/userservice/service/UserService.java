package com.npep.userservice.service;

import com.npep.userservice.model.User;
import com.npep.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User create(User user) {
        return repo.save(user);
    }

    public User getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public User update(Integer id, User userData) {
        return repo.findById(id).map(user -> {
            user.setName(userData.getName());
            user.setEmail(userData.getEmail());
            user.setRole(userData.getRole());
            user.setInterests(userData.getInterests());
            user.setRegion(userData.getRegion());
            return repo.save(user);
        }).orElse(null);
    }

}
