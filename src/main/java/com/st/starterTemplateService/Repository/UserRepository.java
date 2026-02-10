package com.st.starterTemplateService.Repository;

import com.st.starterTemplateService.entity.User;

import java.util.Optional;

public interface UserRepository {
    void save(User user);
    Optional<User> findById(String userId);
}
