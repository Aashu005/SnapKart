package com.example.snapkart.Service;

import com.example.snapkart.Model.Cart;
import com.example.snapkart.Model.Product;
import com.example.snapkart.Model.User;
import com.example.snapkart.Repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;



@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    public Cart getCartByUser(User user) {
        Cart cart = cartRepository.findByUser(user);
        if (cart == null) {
            cart = new Cart();
            cart.setUser(user);
            cart.setProducts(new ArrayList<>());
            cart.setTotalPrice(0.0);
            cartRepository.save(cart);
        }
        return cart;
    }

    public Cart addProductToCart(User user, Product product) {
        Cart cart = getCartByUser(user);
        cart.getProducts().add(product);
        cart.setTotalPrice(cart.getProducts().stream().mapToDouble(Product::getPrice).sum());
        return cartRepository.save(cart);
    }

    public Cart removeProductFromCart(User user, String productId) {
        Cart cart = getCartByUser(user);
        List<Product> updatedProducts = new ArrayList<>();
        for (Product p : cart.getProducts()) {
            if (!p.getId().equals(productId)) {
                updatedProducts.add(p);
            }
        }
        cart.setProducts(updatedProducts);
        cart.setTotalPrice(updatedProducts.stream().mapToDouble(Product::getPrice).sum());
        return cartRepository.save(cart);
    }

    public void clearCart(User user) {
        Cart cart = getCartByUser(user);
        cart.setProducts(new ArrayList<>());
        cart.setTotalPrice(0.0);
        cartRepository.save(cart);
    }
}
