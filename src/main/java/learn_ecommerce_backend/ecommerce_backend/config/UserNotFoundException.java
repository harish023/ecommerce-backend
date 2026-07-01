package learn_ecommerce_backend.ecommerce_backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String message){
        super(message);
    }
}
