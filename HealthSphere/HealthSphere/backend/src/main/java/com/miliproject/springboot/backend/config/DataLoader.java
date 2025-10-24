package com.miliproject.springboot.backend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.miliproject.springboot.backend.model.User;
import com.miliproject.springboot.backend.repository.UserRepository;

@Configuration
public class DataLoader implements CommandLineRunner {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final Environment env; // application.properties access

    public DataLoader(UserRepository repo, PasswordEncoder encoder, Environment env) {
        this.repo = repo;
        this.encoder = encoder;
        this.env = env;
    }

    @Override
    public void run(String... args) {
        if (!repo.existsByUsername("admin")) {
            User a = new User();
            a.setUsername("admin");
            a.setPassword(encoder.encode("admin123"));
            a.setRole(User.Role.ADMIN); 
            a.setStatus(User.Status.ACTIVE);

            // Email properties থেকে পড়া
            String adminEmail = env.getProperty("app.admin.email");
            if (adminEmail == null || adminEmail.isEmpty()) {
                adminEmail = "admin@example.com"; // default fallback
            }
            a.setEmail(adminEmail);

            repo.save(a);
            System.out.println("✅ Default admin created: admin / admin123 with email " + adminEmail);
        }
    }
}
