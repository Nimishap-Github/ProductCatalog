package org.example.productcatalog.models;

public class Product extends Basemodel {

    private String name;
    private String description;
    private String imageUrl;
    private Double price;
    private Category catagory;
    private Boolean isSaleEligible;  //This is why we require dto, should be hidden from 3rd party
}
