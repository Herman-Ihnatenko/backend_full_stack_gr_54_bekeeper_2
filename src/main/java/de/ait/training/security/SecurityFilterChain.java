package de.ait.training.security;

import de.ait.training.model.TvUser;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

public class SecurityFilterChain {
    @RestController
    @RequestMapping("/api/public")
    public class PublicController {

        @GetMapping("/info")
        public String getInfo() {
            return "Добро пожаловать в AIT-TV!";
        }
    }

    @RestController
    @RequestMapping("/api/tv")
    public class TvController {

        @GetMapping("/channels")
        public List<String> getChannels() {
             return List.of("Channel 1", "Channel 2", "Channel 3");
        }

        @GetMapping("/movies")
        public List<String> getMovies() {
             return List.of("Movie 1", "Movie 2", "Movie 3");
        }
    }

    @RestController
    @RequestMapping("/api/admin")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public class AdminController {

        @GetMapping("/users")
        public List<TvUser> getUsers() {
            // return list of users
            return List.of();
        }
    }
}
