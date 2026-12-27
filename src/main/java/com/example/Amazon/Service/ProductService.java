package com.example.Amazon.Service;

import com.example.Amazon.Model.Product;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

@Service
public class ProductService {
    ArrayList<Product> products =new ArrayList<>();

    public ArrayList<Product> getProduct() {
        return products;
    }

    public boolean addProduct(Product product) {
        for (int i = 0; i < products.size(); i++) {
            if(products.get(i).getId().equals(product.getId())){
                return false;
            }
        }
        products.add(product);
        return true;
    }

    public boolean updateProduct(String id, Product product) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                product.setId(id);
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
}

