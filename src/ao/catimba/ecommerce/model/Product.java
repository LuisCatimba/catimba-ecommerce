package ao.catimba.ecommerce.model;

import ao.catimba.ecommerce.utils.generateId;

import java.io.Serializable;

public class Product implements Serializable {
    private String id;
    private String name;
    private double price;

    public Product(String name, double price){
        this.id = generateId.execute();
        this.name = name;
        this.price = price;
    }

    public void setId(String id){
        this.id = id;
    }

    public String getId(){
        return this.id;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName (){
        return this.name;
    }

    public void setPrice(double price){
        this.price = price;
    }

    public double getPrice(){
        return this.price;
    }

}
