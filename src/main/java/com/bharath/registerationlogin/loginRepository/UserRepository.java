package com.bharath.registerationlogin.loginRepository;

import com.bharath.registerationlogin.loginModel.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
