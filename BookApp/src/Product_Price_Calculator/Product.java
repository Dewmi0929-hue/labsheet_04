/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Product_Price_Calculator;



public class Product {
    // 1. Private attributes
    private String productName;
    private double unitPrice;
    private int quantity;

    // 2. Constructor (මෙයාගෙන් තමයි variables වලට අගයන් දෙන්නේ)
    public Product(String productName, double unitPrice, int quantity) {
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    // 3. Getter methods (මේවා ලිව්වම variables පාවිච්චි වෙන නිසා අර warnings අයින් වෙනවා)
    public String getProductName() {
        return productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    // 4. Calculate total price method
    public double calculateTotal() {
        return unitPrice * quantity;
    }

    // 5. Get stock status method
    public String getStockStatus() {
        if (quantity < 5) {
            return "Low Stock";
        } else {
            return "Available";
        }
    }
}