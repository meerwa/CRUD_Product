package org.acme.product.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.acme.product.entity.Product;
import org.acme.product.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ProductService {

    @Inject
    ProductRepository productRepository;

    public List<Product> findAllProducts() {
        return productRepository.listAll();
    }

    public Optional<Product> findProductById(Long id) {
        return productRepository.findByIdOptional(id);
    }

    @Transactional
    public Product createProduct(Product product) {
        productRepository.persist(product);
        return product;
    }

    @Transactional
    public Product updateProduct(Long id, Product updatedProduct) {
        Product existingProduct = productRepository.findByIdOptional(id)
                                                   .orElseThrow(() -> new NotFoundException("Produit non trouvé avec l'ID: " + id));

        existingProduct.name = updatedProduct.name;
        existingProduct.description = updatedProduct.description;
        existingProduct.price = updatedProduct.price;
        existingProduct.stock = updatedProduct.stock;

        // Panache détecte automatiquement les changements et les persiste à la fin de la transaction
        return existingProduct;
    }

    @Transactional
    public void deleteProduct(Long id) {
        boolean deleted = productRepository.deleteById(id);
        if (!deleted) {
            throw new NotFoundException("Produit non trouvé avec l'ID: " + id);
        }
    }
}
