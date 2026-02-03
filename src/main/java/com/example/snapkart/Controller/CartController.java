package com.example.snapkart.Controller;

import com.example.snapkart.Model.Cart;
import com.example.snapkart.Model.Product;
import com.example.snapkart.Model.User;
import com.example.snapkart.Service.CartService;
import com.example.snapkart.Service.ProductService;
import com.example.snapkart.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    @Autowired
    private ProductService productService;

    @GetMapping("/{userId}")
    public Cart getCart(@PathVariable String userId) {
        User user = userService.getAllUsers().stream()
                .filter(u -> u.getId().equals(userId))
                .findFirst().orElse(null);
        return cartService.getCartByUser(user);
    }

    @PostMapping("/add")
    public Cart addProduct(@RequestParam String userId, @RequestParam String productId) {
        User user = userService.getAllUsers().stream()
                .filter(u -> u.getId().equals(userId))
                .findFirst().orElse(null);
        Product product = productService.getProductById(productId);
        return cartService.addProductToCart(user, product);
    }

    @PostMapping("/remove")
    public Cart removeProduct(@RequestParam String userId, @RequestParam String productId) {
        User user = userService.getAllUsers().stream()
                .filter(u -> u.getId().equals(userId))
                .findFirst().orElse(null);
        return cartService.removeProductFromCart(user, productId);
    }

    @PostMapping("/clear")
    public String clearCart(@RequestParam String userId) {
        User user = userService.getAllUsers().stream()
                .filter(u -> u.getId().equals(userId))
                .findFirst().orElse(null);
        cartService.clearCart(user);
        return "Cart cleared!";
    }
}
