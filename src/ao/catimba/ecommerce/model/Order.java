package ao.catimba.ecommerce.model;

import ao.catimba.ecommerce.utils.generateId;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Order implements Serializable {
    private String id;
    private Customer customer;
    private List<Product> products;

    public Order(Customer customer){
        this.id = generateId.execute();
        this.customer = customer;
        this.products = new ArrayList<>();
    }

    public void setId(String id){
        this.id = id;
    }

    public String getId(){
        return this.id;
    }

    public void setCustomer(Customer customer){
        this.customer = customer;
    }

    public Customer getCustomer(){
        return this.customer;
    }

    public void setProducts(List<Product> products){
        this.products = products;
    }

    public List<Product> getProducts(){
        return this.products;
    }
}
