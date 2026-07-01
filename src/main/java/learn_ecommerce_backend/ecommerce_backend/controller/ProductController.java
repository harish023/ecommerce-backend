package learn_ecommerce_backend.ecommerce_backend.controller;

import learn_ecommerce_backend.ecommerce_backend.dto.ProductDTO;
import learn_ecommerce_backend.ecommerce_backend.entity.Product;
import learn_ecommerce_backend.ecommerce_backend.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    private ProductService productService;


    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @PostMapping("/addProduct")
    public boolean addProduct(@RequestBody ProductDTO productDTO) {
        return productService.addProduct(productDTO);
    }

    @GetMapping("/getAll")
    public List<ProductDTO> getAll() {
        return productService.getAllProduct();
    }

    @GetMapping("/getProduct/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productService.getProduct(id);
    }


}
