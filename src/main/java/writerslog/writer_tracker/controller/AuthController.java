package writerslog.writer_tracker.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import writerslog.writer_tracker.model.User;
import writerslog.writer_tracker.service.UserService;
import writerslog.writer_tracker.security.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestParam String username,
                                      @RequestParam String email,
                                      @RequestParam String password) {

        User user = userService.register(username, email, password);
        return ResponseEntity.ok("User registered with id: " + user.getId());
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username,
                                   @RequestParam String password) {

        User user = userService.authenticate(username, password);

        String jwt = jwtService.generateToken(user.getUsername());

        return ResponseEntity.ok(jwt);
    }
}