package br.com.orcaflow.api.security;

import br.com.orcaflow.api.entity.AppUser;
import br.com.orcaflow.api.enums.CompanyStatus;
import br.com.orcaflow.api.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final UserRepository userRepository;

    public JwtAuthenticationFilter(JwtService jwtService, UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authorization = request.getHeader("Authorization");

        if (authorization == null || !authorization.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authorization.substring(7);

        try {
            jwtService.isValid(token);
            var userId = jwtService.extractUserId(token);

            AppUser user = userRepository.findWithCompanyById(userId).orElse(null);
            if (user == null || !user.isActive() || isCompanyBlocked(user)) {
                filterChain.doFilter(request, response);
                return;
            }

            AuthenticatedUser principal = new AuthenticatedUser(
                    user.getId(),
                    user.getCompany().getId(),
                    user.getName(),
                    user.getEmail(),
                    user.getRole()
            );

            var authorities = List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()));
            var authentication = new UsernamePasswordAuthenticationToken(principal, null, authorities);
            SecurityContextHolder.getContext().setAuthentication(authentication);
        } catch (Exception ignored) {
            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request, response);
    }

    private boolean isCompanyBlocked(AppUser user) {
        var company = user.getCompany();
        if (company.getStatus() == CompanyStatus.BLOCKED || company.getStatus() == CompanyStatus.EXPIRED) {
            return true;
        }
        return company.getStatus() == CompanyStatus.TRIAL
                && company.getTrialEndsAt() != null
                && company.getTrialEndsAt().isBefore(LocalDateTime.now());
    }
}
