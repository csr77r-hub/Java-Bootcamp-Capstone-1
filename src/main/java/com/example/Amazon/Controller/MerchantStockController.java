package com.example.Amazon.Controller;

import com.example.Amazon.Api.ApiResponse;
import com.example.Amazon.Model.MerchantStock;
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
            return ResponseEntity.status(400).body(message);
        }
        boolean added=merchantStockService.addMerchantStock(merchantStock);

        if(added){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock added"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant Stock ID already exists"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id, @RequestBody @Valid MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean update = merchantStockService.updateMerchantStock(id, merchantStock);

        if (update) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Not Found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id) {
        boolean delete = merchantStockService.deleteMerchantStock(id);

        if (delete) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Not Found"));
    }
}
