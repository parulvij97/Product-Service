package dev.parul.productservice.services;

import dev.parul.productservice.dtos.FakeStoreProductDTO;
import dev.parul.productservice.models.Category;
import dev.parul.productservice.models.Product;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.view.UrlBasedViewResolver;

import java.util.ArrayList;
import java.util.List;

@Service("fakeStoreService")
public class FakeStoreProductService implements ProductService{

    //private final UrlBasedViewResolver urlBasedViewResolver;

    /*public FakeStoreProductService(UrlBasedViewResolver urlBasedViewResolver) {
        this.urlBasedViewResolver = urlBasedViewResolver;
    }*/

    RestTemplate restTemplate;
    public FakeStoreProductService(@Qualifier("normalRestTemplate") RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    @Override
    public Product getSingleProduct(Long id) {
        //RestTemplate restTemplate = new RestTemplate();
        //FakeStoreProductDTO fakeStoreProductDTO=restTemplate.getForObject(
        // "https://fakestoreapi.com/products/" +id,
        // FakeStoreProductDTO.class);

        ResponseEntity<FakeStoreProductDTO> responseEntity = restTemplate.getForEntity(
                "https://fakestoreapi.com/products/" + id,
                FakeStoreProductDTO.class);
        //if(responseEntity.getStatusCode==HttpStatusCode.valueOf(200)){
          //log the error;
       //}

        FakeStoreProductDTO fakeStoreProductDTO= responseEntity.getBody();



        return fakeStoreProductDTO.toProduct();
    }

    @Override
    public Product createProduct(String title, String description, String image, double price, String category) {
        FakeStoreProductDTO fakeStoreProductDTO=new FakeStoreProductDTO();
        fakeStoreProductDTO.setTitle(title);
        fakeStoreProductDTO.setDescription(description);
        fakeStoreProductDTO.setCategory(category);
        fakeStoreProductDTO.setPrice(price);
        fakeStoreProductDTO.setImage(image);
        FakeStoreProductDTO response= restTemplate.postForObject("https://fakestoreapi.com/products",fakeStoreProductDTO,FakeStoreProductDTO.class);
        return response.toProduct();
    }

    @Override
    public List<Product> getAllProducts() {
        FakeStoreProductDTO[] response=restTemplate.getForObject("https://fakestoreapi.com/products",FakeStoreProductDTO[].class);

        List<Product> products=new ArrayList<>();
        for(FakeStoreProductDTO fakeStoreProductDTO:response){
            products.add(fakeStoreProductDTO.toProduct());
        }
        return products;
    }

}

