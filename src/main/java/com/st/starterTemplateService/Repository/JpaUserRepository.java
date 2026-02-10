package com.st.starterTemplateService.Repository;

import com.st.starterTemplateService.entity.User;

import java.util.Optional;

public class JpaUserRepository implements UserRepository {
    @Override
    public void save(User user) {
        //DB logic
    }

    @Override
    public Optional<User> findById(String userId) {
        return Optional.empty();
    }
}
