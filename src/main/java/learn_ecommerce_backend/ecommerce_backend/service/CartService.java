package learn_ecommerce_backend.ecommerce_backend.service;

import learn_ecommerce_backend.ecommerce_backend.entity.Cart;
import learn_ecommerce_backend.ecommerce_backend.entity.User;
import learn_ecommerce_backend.ecommerce_backend.repository.CartItemRepository;
import learn_ecommerce_backend.ecommerce_backend.repository.CartRepository;
import learn_ecommerce_backend.ecommerce_backend.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;

    public CartService(CartRepository cartRepository, CartItemRepository cartItemRepository, UserRepository userRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.userRepository = userRepository;
    }


    public Cart getCart() {
        User user  = getCurrentUser();
        Optional<Cart> cartOpt = cartRepository.findByUser(user);
        Cart cart = null;

        if(cartOpt.isPresent()){
            cart = cartOpt.get();
        } else {
            cart = new Cart(user);
            cartRepository.save(cart);
        }
        return cart;

    }

    public User getCurrentUser() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

}
