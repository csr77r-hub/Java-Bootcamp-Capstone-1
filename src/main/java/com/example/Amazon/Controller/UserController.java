package com.example.Amazon.Controller;

import com.example.Amazon.Api.ApiResponse;
import com.example.Amazon.Model.User;
import com.example.Amazon.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUser() {
        ArrayList<User> result = userService.getUsers();
        return ResponseEntity.status(200).body(result);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean added = userService.addUser(user);
        if (added) {
            return ResponseEntity.status(200).body(new ApiResponse("User added"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User ID already exists"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id, @RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean update = userService.updateUser(id, user);
        if (update) {
            return ResponseEntity.status(200).body(new ApiResponse("User updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Not Found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) {
        boolean delete = userService.deleteUser(id);
        if (delete) {
            return ResponseEntity.status(200).body(new ApiResponse("User deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Not Found"));
    }

    @PutMapping("/buyProduct/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId) {
        boolean buyProduct = userService.buyProduct(userId, productId, merchantId);

        if (buyProduct) {
            return ResponseEntity.status(200).body(new ApiResponse("Product purchased successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found or Product not found or Merchant not found or insufficient stock or balance"));
    }

    //Extra endpoint number 2
    @PutMapping("/rechargeBalance/{userId}/{amount}")
    public ResponseEntity<?> rechargeBalance(@PathVariable String userId, @PathVariable double amount) {
        boolean rechargeBalance = userService.rechargeBalance(userId, amount);

        if (rechargeBalance) {
            return ResponseEntity.status(200).body(new ApiResponse("Balance recharged successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User not found or Invalid amount"));
    }

    //Extra endpoint number 3
    @GetMapping("/smartPurchasePlanner/{userId}/{productId}/{merchantId}/{quantity}")
    public ResponseEntity<?> smartPurchasePlanner(@PathVariable String userId,@PathVariable String productId,@PathVariable String merchantId,@PathVariable int quantity){
        String smartPurchasePlanner=userService.smartPurchasePlanner(userId, productId, merchantId, quantity);

        if(smartPurchasePlanner != null){
            return ResponseEntity.status(200).body(smartPurchasePlanner);
        }return ResponseEntity.status(400).body(new ApiResponse("User or Product or Merchant or Stock not found or invalid quantity"));
    }

    //Extra endpoint number 4
    @GetMapping("/smartBudgetShopping/{userId}/{categoryId}/{budget}")
    public ResponseEntity<?> smartBudgetShopping(@PathVariable String userId,@PathVariable  String categoryId,@PathVariable double budget){
        String smartBudgetShopping=userService.smartBudgetShopping(userId, categoryId, budget);

        if(smartBudgetShopping != null){
            return ResponseEntity.status(200).body(smartBudgetShopping);
        }return ResponseEntity.status(400).body(new ApiResponse("User or Category not found or invalid budget or insufficient balance"));
    }
}
