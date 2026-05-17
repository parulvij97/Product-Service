package dev.parul.productservice.repositories;

import dev.parul.productservice.models.Product;
import dev.parul.productservice.repositories.projections.ProductWithTitleAndId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {
      Product save(Product entity);
      Product findByIdIs(Long id);
      List<Product> findAll();

      //HQL
      @Query("select p from Product p where p.category.title=:title and p.id=:id")
      Product getProductWithASpecificTitleAndId(@Param("title") String title, @Param("id") Long id);

      //Native SQL Query
      @Query(value= "select * from product where title=:title and id=:id", nativeQuery = true)
      Product getProductWithSomeTitleAndId(@Param("title") String title, @Param("id") Long id);

      @Query("select p.title,p.id from Product p where p.category.title=:title and p.id=:id")
      ProductWithTitleAndId getProductWithTitleAndId(@Param("title") String title, @Param("id") Long id);
}
