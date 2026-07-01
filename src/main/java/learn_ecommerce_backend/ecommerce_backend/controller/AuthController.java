package learn_ecommerce_backend.ecommerce_backend.controller;

import learn_ecommerce_backend.ecommerce_backend.dto.UserDTO;
import learn_ecommerce_backend.ecommerce_backend.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private UserService userService;


    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserDTO registerUser(@RequestBody UserDTO userDTO){
        return userService.registerUser(userDTO);
    }

    @GetMapping("/test")
    public String get(){return "got it..";}

    @PostMapping("/login")
    public String logIn(@RequestParam String email, @RequestParam String password) {
        return userService.authenticateUser(email, password);
    }


}
