package learn_ecommerce_backend.ecommerce_backend.config;

import learn_ecommerce_backend.ecommerce_backend.entity.Product;
import org.springframework.batch.item.ItemProcessor;

public class CustomeItemProcessor implements ItemProcessor<Product, Product> {
    @Override
    public Product process(Product item) throws Exception {
        item.setToggle("processed");
        return item;
    }
}
