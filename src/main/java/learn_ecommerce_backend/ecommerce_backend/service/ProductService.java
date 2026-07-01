package learn_ecommerce_backend.ecommerce_backend.service;

import learn_ecommerce_backend.ecommerce_backend.dto.ProductDTO;
import learn_ecommerce_backend.ecommerce_backend.entity.Product;
import learn_ecommerce_backend.ecommerce_backend.repository.ProductRepositry;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private ProductRepositry productRepositry;


    public ProductService(ProductRepositry productRepositry) {
        this.productRepositry = productRepositry;
    }


    public boolean addProduct(ProductDTO productDTO) {
        productRepositry.save(getProductFromDto(productDTO));
        return true;
    }

    public List<ProductDTO> getAllProduct() {
        List<Product> products = productRepositry.findAll();
        return products.stream().map(this::getDTOFromProduct).toList();
    }

    public Product getProduct(Long id) {
        return productRepositry.findById(id).orElse(null);
    }


    private Product getProductFromDto(ProductDTO productDTO){
        return Product.builder().price(productDTO.getPrice())
                .description(productDTO.getDescription())
                .stock(productDTO.getStock())
                .name(productDTO.getName())
                .build();
    }

    private ProductDTO getDTOFromProduct(Product product){
        return ProductDTO.builder().price(product.getPrice())
                .description(product.getDescription())
                .stock(product.getStock())
                .name(product.getName())
                .build();
    }
}
