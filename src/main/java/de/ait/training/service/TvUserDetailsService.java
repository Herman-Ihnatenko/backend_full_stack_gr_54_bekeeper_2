package de.ait.training.service;

import de.ait.training.model.TvUser;
import de.ait.training.repository.TvUserRepository;
import de.ait.training.security.TvSecurityUser;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class TvUserDetailsService implements UserDetailsService {

    private final TvUserRepository userRepository;

    public TvUserDetailsService(TvUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        TvUser user = userRepository.findByUsername(username).orElseThrow(() ->
                new UsernameNotFoundException("User not found " + username));
        return new TvSecurityUser(user);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
