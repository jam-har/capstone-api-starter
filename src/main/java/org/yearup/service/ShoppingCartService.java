package org.yearup.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.yearup.models.CartItem;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.util.List;

@Service
public class ShoppingCartService
{
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
       // load the user's cart rows, look up each product, and build the ShoppingCart
        ShoppingCart shoppingCart = new ShoppingCart();
        List<CartItem> cartItems = shoppingCartRepository.findByUserId(userId);
        for (CartItem cartItem: cartItems){
            ShoppingCartItem shoppingCartItem = new ShoppingCartItem();
            shoppingCartItem.setProduct(productService.getById(cartItem.getProductId()));
            shoppingCartItem.setQuantity(cartItem.getQuantity());
            shoppingCart.add(shoppingCartItem); //shoppingCart.getItems().put(cartItem.getProductId(), shoppingCartItem); as a possible alternative
        }

        return shoppingCart;
    }

    // add additional methods here
    public ShoppingCart create(CartItem cartItem){
        CartItem existing = shoppingCartRepository.findByUserIdAndProductId(cartItem.getUserId(), cartItem.getProductId());
        ShoppingCart shoppingCart = new ShoppingCart();
        ShoppingCartItem shoppingCartItem = new ShoppingCartItem();
        if (existing != null){
            shoppingCartItem = shoppingCart.get(existing.getProductId());
            shoppingCartItem.setQuantity(existing.getQuantity() + 1);
            existing.setQuantity(existing.getQuantity() + 1);
            shoppingCartRepository.save(existing);
        }else{
            shoppingCartItem.setProduct(productService.getById(cartItem.getProductId()));
            shoppingCartItem.setQuantity(1);
            shoppingCart.add(shoppingCartItem);
            cartItem.setQuantity(1);
            shoppingCartRepository.save(cartItem);
        }
        return getByUserId(cartItem.getUserId());

    }

    public ShoppingCart update(int productId, CartItem cartItem){
        CartItem existing = shoppingCartRepository.findByUserIdAndProductId(cartItem.getUserId(), productId);
        if (existing == null){
            return null;
        }
        ShoppingCart shoppingCart = new ShoppingCart();
        ShoppingCartItem shoppingCartItem = shoppingCart.get(productId);
        if (cartItem.getQuantity() <=0){
            shoppingCartRepository.delete(existing);
        }else {
            shoppingCartItem.setQuantity(cartItem.getQuantity());
            existing.setQuantity(cartItem.getQuantity());;
            shoppingCartRepository.save(existing);
        }

        return getByUserId(existing.getUserId());
    }

    @Transactional
    public ShoppingCart delete(int userId){
        shoppingCartRepository.deleteByUserId(userId);
        return new ShoppingCart();
    }




}
