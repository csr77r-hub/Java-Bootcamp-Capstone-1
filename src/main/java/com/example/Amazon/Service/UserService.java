package com.example.Amazon.Service;

import com.example.Amazon.Model.MerchantStock;
import com.example.Amazon.Model.Product;
import com.example.Amazon.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class UserService {

    private final ProductService productService;
    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;

    ArrayList<User> users=new ArrayList<>();

    public ArrayList<User> getUsers() {
        return users;
    }

    public boolean addUser(User user) {
        for (int i = 0; i < users.size(); i++) {
            if(users.get(i).getId().equals(user.getId())){
                return false;
            }
        }
        users.add(user);
        return true;
    }

    public boolean updateUser(String id, User user) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                user.setId(id);
                users.set(i, user);
                return true;
            }
        }
        return false;
    }

    public boolean deleteUser(String id) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                users.remove(i);
                return true;
            }
        }
        return false;
    }

    public User getUserById(String id){
        for(int i=0;i<users.size();i++){
            if(users.get(i).getId().equals(id)){
                return users.get(i);
            }
        }return null;
    }

    public boolean buyProduct(String userId,String productId, String merchantId){
        User user=getUserById(userId);
        Product product=productService.getProductById(productId);
        MerchantStock merchantStock=merchantStockService.getStockByProductAndMerchant(productId, merchantId);

        if(user == null){
            return false;
        }
        if(product == null){
            return false;
        }
        if(!merchantService.checkMerchantById(merchantId)){
            return false;
        }
        if(merchantStock == null){
            return false;
        }
        if(merchantStock.getStock()<=0){
            return false;
        }
        if(user.getBalance()<product.getPrice()){
            return false;
        }
        user.setBalance(user.getBalance()-product.getPrice());
        merchantStock.setStock(merchantStock.getStock()-1);
        return true;
    }

}
