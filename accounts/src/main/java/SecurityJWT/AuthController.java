package SecurityJWT;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final JwtService jwtService;

    // Spring will now see the @Service above and "wire" it here
    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }
    @PostMapping("/login")
    public String login(@RequestBody AuthRequest authRequest) {
        // In a real app, you would verify the username/password here
        return jwtService.generateToken(authRequest.getUsername());
    }
}
