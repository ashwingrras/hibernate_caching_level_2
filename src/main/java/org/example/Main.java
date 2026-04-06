package org.example;

import org.example.dao.ProductDAO;
import org.example.entity.Product;

public class Main {

    static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // create
        Product p = new Product("Laptop", 50000);
        dao.save(p);

        Long id = p.getId();

        //  get
        System.out.println(" first time get = ");
        System.out.println("product name : "+dao.get(id).getName()); // DB hit

        // get from cache
        System.out.println(" Second time get =  ");
        System.out.println("product name : "+dao.get(id).getName()); // Cache hit

        System.out.println(" third time get =  ");
        System.out.println("product name : "+dao.get(id).getName()); // Cache hit

        System.out.println(" fourth time get =  ");
        System.out.println("product name : "+dao.get(id).getName()); // Cache hit

        // update to db and cache
        System.out.println(" update ");
        dao.update(id, "Gaming Laptop"); // update on both db and cache

        System.out.println(" get after update");
        System.out.println("product name  : "+dao.get(id).getName()); // Updated value from cache

        // delete on db and cache
        System.out.println(" delete ");
        dao.delete(id); // delete from both db and cache

        System.out.println(" get after delete ");
        System.out.println("product get : "+dao.get(id)); // DB hit (cache evicted)
    }
}