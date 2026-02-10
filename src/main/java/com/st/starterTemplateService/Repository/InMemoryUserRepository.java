package com.st.starterTemplateService.Repository;

import com.st.starterTemplateService.entity.User;

import java.util.Optional;

public class InMemoryUserRepository  implements UserRepository{

    @Override
    public void save(User user) {
        // Call internal DB client
    }

    @Override
    public Optional<User> findById(String userId) {
        return Optional.empty();
    }
}
