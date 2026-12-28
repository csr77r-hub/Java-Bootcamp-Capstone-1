package com.example.Amazon.Service;

import com.example.Amazon.Model.MerchantStock;
import com.example.Amazon.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class MerchantStockService {
    private final ProductService productService;
    private final MerchantService merchantService;

    ArrayList<MerchantStock> merchantStocks = new ArrayList<>();

    public ArrayList<MerchantStock> getMerchantStock() {
        return merchantStocks;
    }

    public boolean addMerchantStock(MerchantStock merchantStock) {
        if (merchantStock.getStock() <= 10) {
            return false;
        }
        if (!productService.checkProductById(merchantStock.getProductId())) {
            return false;
        }
        if (!merchantService.checkMerchantById(merchantStock.getMerchantId())) {
            return false;
        }
        for (int i = 0; i < merchantStocks.size(); i++) {
            if (merchantStocks.get(i).getId().equals(merchantStock.getId())) {
                return false;
            }
            if (merchantStocks.get(i).getProductId().equals(merchantStock.getProductId()) && merchantStocks.get(i).getMerchantId().equals(merchantStock.getMerchantId())) {
                return false;
            }
        }
        merchantStocks.add(merchantStock);
        return true;
    }

    public boolean updateMerchantStock(String id, MerchantStock merchantStock) {
        if (!productService.checkProductById(merchantStock.getProductId())) {
            return false;
        }
        if (!merchantService.checkMerchantById(merchantStock.getMerchantId())) {
            return false;
        }
        for (int i = 0; i < merchantStocks.size(); i++) {
            if (!merchantStocks.get(i).getId().equals(id) && merchantStocks.get(i).getProductId().equals(merchantStock.getProductId()) && merchantStocks.get(i).getMerchantId().equals(merchantStock.getMerchantId())) {
                return false;
            }
        }
        for (int i = 0; i < merchantStocks.size(); i++) {
            if (merchantStocks.get(i).getId().equals(id)) {
                merchantStock.setId(id);
                merchantStocks.set(i, merchantStock);
                return true;
            }
        }
        return false;
    }

    public boolean deleteMerchantStock(String id) {
        for (int i = 0; i < merchantStocks.size(); i++) {
            if (merchantStocks.get(i).getId().equals(id)) {
                merchantStocks.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean increasingStockOfExistingProduct(String productId, String merchantId, int amount) {
        if (!(amount > 0)) {
            return false;
        }
        if (!productService.checkProductById(productId)) {
            return false;
        }
        if (!merchantService.checkMerchantById(merchantId)) {
            return false;
        }
        for (int i = 0; i < merchantStocks.size(); i++) {
            if (merchantStocks.get(i).getProductId().equals(productId)
                    && merchantStocks.get(i).getMerchantId().equals(merchantId)) {
                merchantStocks.get(i).setStock(merchantStocks.get(i).getStock() + amount);
                return true;
            }
        }
        return false;
    }

    public MerchantStock getStockByProductAndMerchant(String productId, String merchantId) {
        for (int i = 0; i < merchantStocks.size(); i++) {
            if (merchantStocks.get(i).getProductId().equals(productId) && merchantStocks.get(i).getMerchantId().equals(merchantId)) {
                return merchantStocks.get(i);
            }
        }
        return null;
    }

    //Extra endpoint number 1
    public boolean smartStockDiscount(String productId) {
        Product product = productService.getProductById(productId);
        int totalStock = 0;
        double discount;

        if (product == null||product.isDiscountApplied()) {
            return false;
        }
        for (int i = 0; i < merchantStocks.size(); i++) {
            if (merchantStocks.get(i).getProductId().equals(productId)
                    && merchantService.checkMerchantById(merchantStocks.get(i).getMerchantId())) {

                totalStock += merchantStocks.get(i).getStock();
            }
        }

        if (totalStock >= 200) {
            discount = 20;
        } else if (totalStock >= 100) {
            discount = 15;
        } else if (totalStock >= 50) {
            discount = 10;
        } else {
            return false;
        }

        product.setPrice(product.getPrice() - (product.getPrice() * discount / 100));
        product.setDiscountApplied(true);
        return true;
    }

    //Extra endpoint number 5
    public Product findCheapestProduct(String categoryId){

        Product cheapestProduct=null;

        for(int i=0;i<merchantStocks.size();i++){
            Product product=productService.getProductById(merchantStocks.get(i).getProductId());

            if(product != null && product.getCategoryId().equals(categoryId)
                && merchantStocks.get(i).getStock()>0
                && merchantService.checkMerchantById(merchantStocks.get(i).getMerchantId())){

              if(cheapestProduct == null || product.getPrice()<cheapestProduct.getPrice()){
                  cheapestProduct=product;
              }
            }
        }return cheapestProduct;
    }

}
