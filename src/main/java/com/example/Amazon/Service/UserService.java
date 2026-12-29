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
    private final CategoryService categoryService;
    private final MerchantStockService merchantStockService;

    ArrayList<User> users = new ArrayList<>();

    public ArrayList<User> getUsers() {
        return users;
    }

    public boolean addUser(User user) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(user.getId())) {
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

    public User getUserById(String id) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                return users.get(i);
            }
        }
        return null;
    }

    public int buyProduct(String userId, String productId, String merchantId) {
        User user = getUserById(userId);
        Product product = productService.getProductById(productId);
        MerchantStock merchantStock = merchantStockService.getStockByProductAndMerchant(productId, merchantId);

        if (user == null) {
            return 2;
        }
        if (product == null) {
            return 3;
        }
        if (!merchantService.checkMerchantById(merchantId)) {
            return 4;
        }
        if (merchantStock == null) {
            return 5;
        }
        if (merchantStock.getStock() <= 0) {
            return 6;
        }
        if (user.getBalance() < product.getPrice()) {
            return 7;
        }
        user.setBalance(user.getBalance() - product.getPrice());
        merchantStock.setStock(merchantStock.getStock() - 1);
        return 1;
    }


    //Extra endpoint number 2
    public int rechargeBalance(String userId, double amount) {
        double bonus=0;
        if(amount<=0||!Double.isFinite(amount)){
            return 2;
        }

        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(userId)) {
                if (amount > 1000) {
                    bonus=amount*0.15;
                }else if (amount>=250){
                    bonus=amount*0.10;
                }
                users.get(i).setBalance(users.get(i).getBalance() + amount+bonus);
                return 1;
            }
        }
        return 3;
    }

    //Extra endpoint number 3
    public String smartPurchasePlanner(String userId, String productId, String merchantId, int quantity) {
        User user = getUserById(userId);
        Product product = productService.getProductById(productId);
        MerchantStock merchantStock = merchantStockService.getStockByProductAndMerchant(productId, merchantId);

        if (user == null) {
            return "User not found";
        }
        if (product == null) {
            return "Product not found";
        }
        if (!merchantService.checkMerchantById(merchantId)) {
            return "Merchant not found";
        }
        if (merchantStock == null) {
            return "Merchant Stock not found";
        }
        if (quantity <= 0) {
            return "Invalid quantity";
        }

        double totalPrice = product.getPrice()*quantity;
        double missingAmount=0;

        if(user.getBalance()< totalPrice){
            missingAmount= totalPrice -user.getBalance();
        }

        int maxQuantity=(int) ((user.getBalance())/product.getPrice());
        if(maxQuantity>merchantStock.getStock()){
            maxQuantity=merchantStock.getStock();
        }

        return "Total price: " + totalPrice
                + "\nCurrent balance: " + user.getBalance()
                + "\nMissing amount: " + missingAmount
                + "\nAvailable stock: " + merchantStock.getStock()
                + "\nMaximum affordable quantity: " + maxQuantity
                + "\nCan purchase: " + (quantity <= maxQuantity);

    }

    //Extra endpoint number 4
    public String smartBudgetShopping(String userId,String categoryId,double budget){
        User user=getUserById(userId);

        if(user == null ){
            return "User not found";
        }

        if(budget<=0 || !Double.isFinite(budget)){
            return "Invalid budget";
        }

        if(budget>user.getBalance()){
            return "Insufficient balance";
        }

        if(!categoryService.checkCategoryById(categoryId)){
            return "Category not found";
        }

        ArrayList<Product> products=productService.getProduct();
        ArrayList<Product> suggestedProducts=new ArrayList<>();
        double totalPrice=0;
        ArrayList<MerchantStock> merchantStocks=merchantStockService.getMerchantStock();

        for(int i=0;i<products.size();i++){
            if(products.get(i).getCategoryId().equals(categoryId)){
                boolean available=false;

                for(int j=0;j<merchantStocks.size();j++){
                    if(merchantStocks.get(j).getProductId().equals(products.get(i).getId())
                            && merchantStocks.get(j).getStock()>0
                            && merchantService.checkMerchantById(merchantStocks.get(j).getMerchantId())){
                        available=true;
                        break;
                    }
                }
                if(available && totalPrice+products.get(i).getPrice()<=budget){
                    suggestedProducts.add(products.get(i));
                    totalPrice+=products.get(i).getPrice();
                }
            }
        }
        if(suggestedProducts.isEmpty()){
            return "No available products";
        }
        double remainingBudget=budget-totalPrice;

        String result="Suggested Products: \n";
        for(int i=0;i<suggestedProducts.size();i++){
            result+=suggestedProducts.get(i).getName()
                    + " - " +suggestedProducts.get(i).getPrice()
                    +" SAR\n";
        }
        return result + "\nTotal price: "+totalPrice
                +"\nRemaining budget: "+remainingBudget;

    }

}
