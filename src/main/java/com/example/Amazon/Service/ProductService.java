package com.example.Amazon.Service;

import com.example.Amazon.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final CategoryService categoryService;
    ArrayList<Product> products = new ArrayList<>();

    public ArrayList<Product> getProduct() {
        return products;
    }

    public boolean addProduct(Product product) {
        if (!categoryService.checkCategoryById(product.getCategoryId())) {
            return false;
        }
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(product.getId())) {
                return false;
            }
        }
        product.setDiscountApplied(false);
        products.add(product);
        return true;
    }

    public boolean updateProduct(String id, Product product) {
        if (!categoryService.checkCategoryById(product.getCategoryId())) {
            return false;
        }
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                product.setId(id);
                product.setDiscountApplied(products.get(i).isDiscountApplied());
                products.set(i, product);
                return true;
            }
        }
        return false;
    }

    public boolean deleteProduct(String id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean checkProductById(String id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public Product getProductById(String id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                return products.get(i);
            }
        }
        return null;
    }

}

