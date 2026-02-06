package writerslog.writer_tracker.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import writerslog.writer_tracker.model.User;
import writerslog.writer_tracker.repository.UserRepository;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    UserRepository userRepository;

    @Mock
    PasswordEncoder passwordEncoder;

    @InjectMocks
    UserService userService;

    @Test
    void register_hashesPassword() {

        when(userRepository.findByUsername("lisa"))
                .thenReturn(Optional.empty());
        when(userRepository.findByEmail("lisa@test.com"))
                .thenReturn(Optional.empty());
        when(passwordEncoder.encode("secret"))
                .thenReturn("HASHED");

        // 👇 Create a real User that save() will return
        when(userRepository.save(any()))
                .thenReturn(
                        new User(
                                "lisa",
                                "lisa@test.com",
                                "HASHED",
                                "ROLE_USER"
                        )
                );

        User user = userService.register(
                "lisa",
                "lisa@test.com",
                "secret"
        );

        assertNotNull(user);                // 🔒 sanity check
        assertEquals("HASHED", user.getPassword());
        verify(passwordEncoder).encode("secret");
    }


}