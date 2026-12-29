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
            return ResponseEntity.status(400).body(new ApiResponse(message));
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
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean update = userService.updateUser(id, user);

        if (update) {
            return ResponseEntity.status(200).body(new ApiResponse("User updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User Not Found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) {
        boolean delete = userService.deleteUser(id);
        if (delete) {
            return ResponseEntity.status(200).body(new ApiResponse("User deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User Not Found"));
    }

    @PutMapping("/buyProduct/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId) {
        int buyProduct = userService.buyProduct(userId, productId, merchantId);

        if (buyProduct==2) {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        if (buyProduct==3) {
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }
        if (buyProduct==4) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }
        if (buyProduct==5) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found"));
        }
        if (buyProduct==6) {
            return ResponseEntity.status(400).body(new ApiResponse("Insufficient stock"));
        }
        if (buyProduct==7) {
            return ResponseEntity.status(400).body(new ApiResponse("Insufficient balance"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Product purchased successfully"));
    }

    //Extra endpoint number 2
    @PutMapping("/rechargeBalance/{userId}/{amount}")
    public ResponseEntity<?> rechargeBalance(@PathVariable String userId, @PathVariable double amount) {
        int rechargeBalance = userService.rechargeBalance(userId, amount);

        if (rechargeBalance==2) {
            return ResponseEntity.status(400).body(new ApiResponse("Invalid amount"));
        }
        if (rechargeBalance==3) {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Balance recharged successfully"));
    }

    //Extra endpoint number 3
    @GetMapping("/smartPurchasePlanner/{userId}/{productId}/{merchantId}/{quantity}")
    public ResponseEntity<?> smartPurchasePlanner(@PathVariable String userId,@PathVariable String productId,@PathVariable String merchantId,@PathVariable int quantity){
        String smartPurchasePlanner=userService.smartPurchasePlanner(userId, productId, merchantId, quantity);

        if(smartPurchasePlanner.equalsIgnoreCase("User not found")){
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        if(smartPurchasePlanner.equalsIgnoreCase("Product not found")){
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }
        if(smartPurchasePlanner.equalsIgnoreCase("Merchant Stock not found")){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant Stock not found"));
        }
        if(smartPurchasePlanner.equalsIgnoreCase("Merchant not found")){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }
        if(smartPurchasePlanner.equalsIgnoreCase("Invalid quantity")){
            return ResponseEntity.status(400).body(new ApiResponse("Invalid quantity"));
        }
        return ResponseEntity.status(200).body(new ApiResponse(smartPurchasePlanner));
    }

    //Extra endpoint number 4
    @GetMapping("/smartBudgetShopping/{userId}/{categoryId}/{budget}")
    public ResponseEntity<?> smartBudgetShopping(@PathVariable String userId,@PathVariable  String categoryId,@PathVariable double budget){
        String smartBudgetShopping=userService.smartBudgetShopping(userId, categoryId, budget);

        if(smartBudgetShopping .equalsIgnoreCase("User not found")){
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        if(smartBudgetShopping .equalsIgnoreCase("Invalid budget")){
            return ResponseEntity.status(400).body(new ApiResponse("Invalid budget"));
        }
        if(smartBudgetShopping .equalsIgnoreCase("Insufficient balance")){
            return ResponseEntity.status(400).body(new ApiResponse("Insufficient balance"));
        }
        if(smartBudgetShopping .equalsIgnoreCase("Category not found")){
            return ResponseEntity.status(400).body(new ApiResponse("Category not found"));
        }
        if(smartBudgetShopping .equalsIgnoreCase("No available products")){
            return ResponseEntity.status(400).body(new ApiResponse("No available products"));
        }
        return ResponseEntity.status(200).body(new ApiResponse(smartBudgetShopping));
    }
}
