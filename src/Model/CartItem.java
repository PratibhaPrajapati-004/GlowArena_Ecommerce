/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import java.math.BigDecimal;

/**
 *
 * @author PRATIBHA
 */
public class CartItem {
    private int productId;
    private String name;
    private BigDecimal price;
    private int qty;

    public CartItem(int productId, String name, BigDecimal price, int qty) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.qty = qty;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    public BigDecimal getTotal() { return price.multiply(BigDecimal.valueOf(qty)); }
}
