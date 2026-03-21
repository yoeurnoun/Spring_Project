package SecurityJWT;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        final String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 1. Extract token
        final String jwt = authHeader.substring(7);

        // 2. Validate & Set SecurityContext
        // (Add your JwtService.extractUsername and SecurityContext logic here)
        // Example:
        // String username = jwtService.extractUsername(jwt);
        // if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
        //     ... set authentication ...
        // }

        // 3. CRITICAL: Move to the next filter/controller
        filterChain.doFilter(request, response);
    }
}
