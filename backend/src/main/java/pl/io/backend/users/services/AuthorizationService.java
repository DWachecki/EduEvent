package pl.io.backend.users.services;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import pl.io.backend.users.api.AuthorizationProvider;
import pl.io.backend.users.api.UserProvider;
import pl.io.backend.users.api.UserInfo;
import pl.io.backend.users.models.User;

import java.util.Locale;
import java.util.Optional;

@Service
public class AuthorizationService
        implements AuthorizationProvider {

    private final UserProvider userProvider;

    public AuthorizationService(UserProvider userProvider) {
        this.userProvider = userProvider;
    }

    @Override
    public Optional<UserInfo> getCurrentUser() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated() ||
                !(authentication.getPrincipal() instanceof User user)) {
            return Optional.empty();
        }

        return userProvider.findUser(user.getId());
    }

    @Override
    public boolean isAuthenticated() {
        return getCurrentUser().isPresent();
    }

    @Override
    public boolean hasRole(String role) {
        return getCurrentUser()
            .map(user -> user.role().toUpperCase(Locale.ROOT)
                .equals(role.toUpperCase(Locale.ROOT))).orElse(false);
    }
}