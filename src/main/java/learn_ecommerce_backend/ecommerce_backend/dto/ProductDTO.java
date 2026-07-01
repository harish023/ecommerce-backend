package learn_ecommerce_backend.ecommerce_backend.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductDTO {
    private String name;
    private String description;
    private double price;
    private int stock;
}
