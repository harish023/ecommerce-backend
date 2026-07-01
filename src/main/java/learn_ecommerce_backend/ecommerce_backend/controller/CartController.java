package learn_ecommerce_backend.ecommerce_backend.controller;

import learn_ecommerce_backend.ecommerce_backend.entity.Cart;
import learn_ecommerce_backend.ecommerce_backend.service.CartService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cart")
public class CartController {

    private CartService cartService;


    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/get")
    public Cart getCart(){
        return cartService.getCart();
    }
}
