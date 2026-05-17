package dev.parul.productservice.controllers;

import dev.parul.productservice.commons.AuthenticationCommons;
import dev.parul.productservice.dtos.CreateProductRequestDTO;
import dev.parul.productservice.dtos.ErrorDTO;
import dev.parul.productservice.dtos.UserDto;
import dev.parul.productservice.models.Product;
import dev.parul.productservice.services.ProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController
{

    private final AuthenticationCommons authenticationCommons;
    ProductService productService;

        public ProductController(@Qualifier("fakeStoreService") ProductService productService, AuthenticationCommons authenticationCommons){
            this.productService = productService;
            this.authenticationCommons = authenticationCommons;
        }

        @PostMapping("/products")
        public Product createProduct(@RequestBody
                                     CreateProductRequestDTO createProductRequestDTO){
            return productService.createProduct(createProductRequestDTO.getTitle(), createProductRequestDTO.getDescription(), createProductRequestDTO.getImage(), createProductRequestDTO.getPrice(), createProductRequestDTO.getCategory());
        }

        @GetMapping("/products")
        public ResponseEntity<List<Product>> getAllProducts(){
            List<Product> response= productService.getAllProducts();
            ResponseEntity<List<Product>> data=new ResponseEntity<>(response, HttpStatusCode.valueOf(202));
            return data;
        }

        @GetMapping("/products/{id}")
        public Product getProductById(@PathVariable("id") Long id,@RequestHeader("Authorization") String token){
            UserDto userDto=authenticationCommons.validateToken(token);
            if(userDto==null){
                return null;
            }
            return productService.getSingleProduct(id);
        }

        public void deleteProduct(Long id){

        }
        /*@ExceptionHandler(NullPointerException.class)
        public ResponseEntity<ErrorDTO> handleException(){
            ErrorDTO error=new ErrorDTO();
            error.setMessage("Something went wrong . Please try again");
            ResponseEntity<ErrorDTO> responseEntity=new ResponseEntity<>(error,HttpStatusCode.valueOf(404));
            return responseEntity;
        }*/

    }


