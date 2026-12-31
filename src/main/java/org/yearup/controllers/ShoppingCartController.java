package org.yearup.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.CartItem;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.models.User;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

// convert this class to a REST controller
// only logged in users should have access to these actions
@RestController
@RequestMapping("/cart")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ShoppingCartController
{
    // a shopping cart controller depends on the service layer
    @Autowired
    private ShoppingCartService shoppingCartService;
    private UserService userService;

    public ShoppingCartController(ShoppingCartService shoppingCartService, UserService userService) {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }

    // each method in this controller requires a Principal object as a parameter
    @GetMapping
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<ShoppingCart> getCart(Principal principal)
    {
        // get the currently logged in username
        String userName = principal.getName();
        // find database user by username
        User user = userService.getByUserName(userName);
        int userId = user.getId();
        // use the shoppingCartService to get all items in the cart and return the cart
        ShoppingCart shoppingCart = shoppingCartService.getByUserId(userId);
        return ResponseEntity.ok(shoppingCart);
    }

    @PostMapping("/products/{productId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ShoppingCart> addItem(@PathVariable int productId, Principal principal){
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();
        CartItem cartItem = new CartItem();
        cartItem.setUserId(userId);
        cartItem.setProductId(productId);
        ShoppingCart saved = shoppingCartService.create(cartItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    // add a POST method to add a product to the cart - the url should be
    // http://localhost:8080/cart/products/15  (15 is the productId to be added)
    // return the updated cart with status 201 Created

    @PutMapping("/products/{productId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ShoppingCart> updateItem(@PathVariable int productId, @Valid @RequestBody ShoppingCartItem shoppingCartItem, Principal principal){
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();
        CartItem cartItem = new CartItem();
        cartItem.setUserId(userId);
        ShoppingCart updated = shoppingCartService.update(productId, cartItem);
        if (updated == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No items in your cart matching id" + productId);
        return ResponseEntity.ok(updated);
    }
    // add a PUT method to update an existing product in the cart - the url should be
    // http://localhost:8080/cart/products/15  (15 is the productId to be updated)
    // the BODY should be a ShoppingCartItem - quantity is the only value that will be updated; return the cart (200 OK)

    @DeleteMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ShoppingCart> deleteCart(Principal principal) {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();
        if (shoppingCartService.getByUserId(userId) == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No items in the cart for this user");

        ShoppingCart shoppingCart = shoppingCartService.delete(userId);
        return ResponseEntity.ok(shoppingCart);
    }
    // add a DELETE method to clear all products from the current users cart
    // http://localhost:8080/cart  - return the (now empty) cart so the front end can refresh it (200 OK)

}
