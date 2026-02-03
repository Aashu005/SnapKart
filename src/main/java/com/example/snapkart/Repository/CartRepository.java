package com.example.snapkart.Repository;

import com.example.snapkart.Model.Cart;
import com.example.snapkart.Model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

public interface CartRepository extends MongoRepository<Cart, String> {
    Cart findByUser(User user);
}
