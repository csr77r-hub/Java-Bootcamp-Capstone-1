package com.example.Amazon.Controller;

import com.example.Amazon.Api.ApiResponse;
import com.example.Amazon.Model.MerchantStock;
import com.example.Amazon.Model.Product;
import com.example.Amazon.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/merchantStock")
@RequiredArgsConstructor
public class MerchantStockController {
    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStock() {
        ArrayList<MerchantStock> result = merchantStockService.getMerchantStock();
        return ResponseEntity.status(200).body(result);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@RequestBody @Valid MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        int added=merchantStockService.addMerchantStock(merchantStock);

        if(added==2){
            return ResponseEntity.status(400).body(new ApiResponse("Initial stock must be more than 10"));
        }
        if(added==3){
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }
        if(added==4){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }
        if(added==5){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant Stock ID already exists"));
        }
        if(added==6){
            return ResponseEntity.status(400).body(new ApiResponse("This merchant already has stock for this product"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id, @RequestBody @Valid MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        int update = merchantStockService.updateMerchantStock(id, merchantStock);

        if (update==2) {
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }
        if (update==3) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }
        if (update==4) {
            return ResponseEntity.status(400).body(new ApiResponse("Duplicate merchant stock"));
        }
        if (update==5) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant Stock not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id) {
        boolean delete = merchantStockService.deleteMerchantStock(id);

        if (delete) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant Stock not found"));
    }

    @PutMapping("/increaseStock/{productId}/{merchantId}/{amount}")
    public ResponseEntity<?> increasingStockOfExistingProduct(@PathVariable String productId, @PathVariable String merchantId, @PathVariable int amount){
        int increaseStock=merchantStockService.increasingStockOfExistingProduct(productId, merchantId, amount);
        if (increaseStock==2) {
            return ResponseEntity.status(400).body(new ApiResponse("Amount should be greater than zero"));
        }
        if (increaseStock==3) {
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }
        if (increaseStock==4) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }
        if (increaseStock==5) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant Stock not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Stock increased successfully"));
    }

    //Extra endpoint number 1
    @PutMapping("/smartStockDiscount/{productId}")
    public ResponseEntity<?> smartStockDiscount(@PathVariable String productId){
        int smartStockDiscount=merchantStockService.smartStockDiscount(productId);//or insufficient stock or discount already applied

        if(smartStockDiscount==2){
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }
        if(smartStockDiscount==3){
            return ResponseEntity.status(400).body(new ApiResponse("Discount already applied"));
        }
        if(smartStockDiscount==4){
            return ResponseEntity.status(400).body(new ApiResponse("Insufficient stock"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Smart discount applied successfully"));
    }

    //Extra endpoint number 5
    @GetMapping("/findCheapestProduct/{categoryId}")
    public ResponseEntity<?> findCheapestProduct(@PathVariable String categoryId){
        Product findCheapestProduct=merchantStockService.findCheapestProduct(categoryId);

        if(findCheapestProduct != null){
            return ResponseEntity.status(200).body(findCheapestProduct);
        }return ResponseEntity.status(400).body(new ApiResponse("No available products found in this category"));
    }
}
