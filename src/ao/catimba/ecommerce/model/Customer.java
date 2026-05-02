package ao.catimba.ecommerce.model;

import ao.catimba.ecommerce.utils.generateId;

import java.io.Serializable;

public class Customer implements Serializable {
    private String id;
    private String fullName;
    private String document;
    private String email;
    private String phone;

    public Customer(String fullName, String document, String email, String phone){
        this.fullName = fullName;
        this.document = document;
        this.email = email;
        this.phone = phone;
    }

    public void setId(String id){
        this.id = id;
    }

    public String getId(){
        return this.id;
    }

    public void setFullName(String fullName){
        this.fullName = fullName;
    }

    public String getFullName(){
        return this.fullName;
    }

    public void setDocument(String document){
        this.document = document;
    }

    public String getDocument(){
        return this.document;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail(){
        return this.email;
    }

    public void setPhone(String phone){
        this.phone = phone;
    }

    public String getPhone(){
        return this.phone;
    }
}
