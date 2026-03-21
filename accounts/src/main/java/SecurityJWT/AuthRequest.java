package SecurityJWT;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AuthRequest {// Getters and Setters
    private String username;
    private String password;

    // Default constructor (Required for JSON mapping)
    public AuthRequest() {}

    public AuthRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

}
