package dev.parul.productservice.services;

import dev.parul.productservice.models.Category;
import dev.parul.productservice.models.Product;
import dev.parul.productservice.repositories.CategoryRepository;
import dev.parul.productservice.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("selfProductService")
public class SelfProductService implements ProductService{

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public SelfProductService (ProductRepository productRepository,CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Product getSingleProduct(Long id) {
        return productRepository.findByIdIs(id);
    }

    @Override
    public Product createProduct(String title, String description, String image, double price, String categoryTitle) {
        Product product = new Product();
        product.setTitle(title);
        product.setDescription(description);
        product.setPrice(price);
        product.setImageUrl(image);

        Category category=categoryRepository.findByTitle(categoryTitle);
        if(category==null){
            Category save=new Category();
            save.setTitle(categoryTitle);
            category=categoryRepository.save(save);
        }
        product.setCategory(category);
        return productRepository.save(product);

    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}
