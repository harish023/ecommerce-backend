package learn_ecommerce_backend.ecommerce_backend.service;

import learn_ecommerce_backend.ecommerce_backend.dto.UserDTO;
import learn_ecommerce_backend.ecommerce_backend.entity.User;
import learn_ecommerce_backend.ecommerce_backend.repository.UserRepository;
import learn_ecommerce_backend.ecommerce_backend.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder encoder;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDTO registerUser(UserDTO userDTO){
        userDTO.setPassword(encoder.encode(userDTO.getPassword()));
        userRepository.save(getUserFromDTO(userDTO));
        return userDTO;
    }

    public String authenticateUser(String userName, String password){
        User user = userRepository.findByEmail(userName)
                .orElseThrow(()-> new UsernameNotFoundException("Invalid user name"));
        if(!encoder.matches(password, user.getPassword())){
            throw new RuntimeException("Incorrect password");
        }
        return new JwtUtil().getnrateToken(user.getEmail());
    }


    private User getUserFromDTO(UserDTO userDTO){
        return User.builder().name(userDTO.getName())
                .email(userDTO.getEmail())
                .password(userDTO.getPassword())
                .build();
    }

}
