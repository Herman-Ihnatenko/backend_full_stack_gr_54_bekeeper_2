package de.ait.training.config;

import de.ait.training.model.AppUser;
import de.ait.training.model.TvUser;
import de.ait.training.repository.AppUserRepository;
import de.ait.training.repository.TvUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class InitData {
    @Bean
    CommandLineRunner initUSers(AppUserRepository appUserRepository, TvUserRepository tvUserRepository,
                                PasswordEncoder passwordEncoder) {
        return args -> {
            if(appUserRepository.count() == 0) {
                String userPassword = passwordEncoder.encode("user123");
                String adminPassword = passwordEncoder.encode("admin123");
                String tvPassword = passwordEncoder.encode("tv123");

                AppUser appUser = new AppUser("user",userPassword, "ROLE_USER");
                AppUser adminUser = new AppUser("admin",adminPassword, "ROLE_ADMIN");
                TvUser tvUser = new TvUser("tv", tvPassword, "ROLE_USER", true);

                appUserRepository.save(appUser);
                appUserRepository.save(adminUser);
                tvUserRepository.save(tvUser);
            }
        };
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
