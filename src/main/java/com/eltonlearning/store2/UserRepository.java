package com.eltonlearning.store2;

public interface UserRepository {
    void save(User user);
    User findByEmail(String email);
}
