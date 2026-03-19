package org.acme.product.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.acme.product.entity.Product;

@ApplicationScoped
public class ProductRepository implements PanacheRepository<Product> {
    // Panache fournit déjà les méthodes CRUD de base (persist, findById, listAll, delete, etc.)
    // Vous pouvez ajouter ici des méthodes de recherche personnalisées si nécessaire.
    // Exemple: public Product findByName(String name) { return find("name", name).firstResult(); }
}
