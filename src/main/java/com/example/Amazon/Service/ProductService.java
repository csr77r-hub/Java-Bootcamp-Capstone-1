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

    public int addProduct(Product product) {
        if (!categoryService.checkCategoryById(product.getCategoryId())) {
            return 2;
        }
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(product.getId())) {
                return 3;
            }
        }
        product.setDiscountApplied(false);
        products.add(product);
        return 1;
    }

    public int updateProduct(String id, Product product) {
        if (!categoryService.checkCategoryById(product.getCategoryId())) {
            return 2;
        }
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                product.setId(id);
                product.setDiscountApplied(products.get(i).isDiscountApplied());
                products.set(i, product);
                return 1;
            }
        }
        return 3;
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

