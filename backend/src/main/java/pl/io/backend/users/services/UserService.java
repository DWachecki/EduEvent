package pl.io.backend.users.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pl.io.backend.users.dto.users.CreateUserRequest;
import pl.io.backend.users.exceptions.BadRequest;
import pl.io.backend.users.exceptions.ResourceNotFound;
import pl.io.backend.users.mappers.entity.UserMapper;
import pl.io.backend.users.models.Admin;
import pl.io.backend.users.models.Organizer;
import pl.io.backend.users.models.Participant;
import pl.io.backend.users.models.User;
import pl.io.backend.users.repositories.UserRepository;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    public User findById(UUID id) {
        return UserMapper.toModel(
                userRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFound("User not found")));
    }

    public User save(CreateUserRequest user) {

        String hash = passwordEncoder.encode(user.password);

        User reqUser = switch (user.type.toLowerCase()) {
            case "admin" -> new Admin(user.username, user.firstName, user.lastName, user.email, hash);
            case "organizer" -> new Organizer(user.username, user.firstName, user.lastName, user.email, hash);
            case "participant" -> new Participant(user.username, user.firstName, user.lastName, user.email, hash);
            default -> throw new BadRequest("Invalid user type");
        };

        return UserMapper.toModel(
                userRepository.save(UserMapper.toEntity(reqUser))
        );
    }

    public List<User> findAll() {
        return userRepository.findAll().stream().map(UserMapper::toModel).toList();
    }


}
