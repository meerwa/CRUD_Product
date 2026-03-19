package org.acme.product.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Product extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @NotBlank(message = "Le nom du produit ne peut pas être vide")
    public String name;

    public String description;

    @NotNull(message = "Le prix du produit ne peut pas être nul")
    @Min(value = 0, message = "Le prix doit être positif")
    public Double price;

    @Min(value = 0, message = "Le stock doit être positif ou nul")
    public int stock;

    public Product() {
    }

    public Product(String name, String description, Double price, int stock) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }


}
