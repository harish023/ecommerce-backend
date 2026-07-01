package learn_ecommerce_backend.ecommerce_backend.service;

import learn_ecommerce_backend.ecommerce_backend.config.UserNotFoundException;
import learn_ecommerce_backend.ecommerce_backend.entity.User;
import learn_ecommerce_backend.ecommerce_backend.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomUserDetailService implements UserDetailsService {

    private UserRepository userRepository;

    public CustomUserDetailService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username)   {
        User user = userRepository.findByEmail(username)
                .orElseThrow(()-> new UserNotFoundException("User not found"));

        return new org.springframework.security.core.userdetails.User(
                    user.getEmail(),
                    user.getPassword(),
                List.of(new SimpleGrantedAuthority(user.getRole()))
                );
    }
}
