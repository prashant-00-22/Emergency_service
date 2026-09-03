package com.example.Emergencyservices.config;

import com.example.Emergencyservices.model.Role;
import com.example.Emergencyservices.model.User;
import com.example.Emergencyservices.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DemoDataLoader implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DemoDataLoader.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DemoDataLoader(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        final String demoEmail = "demo@carecircle.com";
        if (userRepository.findByEmail(demoEmail).isPresent()) {
            return;
        }
        User demo = new User();
        demo.setName("Demo Patient");
        demo.setEmail(demoEmail);
        demo.setPassword(passwordEncoder.encode("password123"));
        demo.setRole(Role.PATIENT);
        demo.setPhone("+1 555-0100");
        userRepository.save(demo);
        log.info("Seeded demo account: {} / password123", demoEmail);
    }
}
