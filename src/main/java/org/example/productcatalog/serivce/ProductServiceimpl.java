package org.example.productcatalog.serivce;

import org.example.productcatalog.dto.ProductDto;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceimpl implements ProductService {
    @Override
    public ProductDto getProudctDetailsById(Long id) {
        ProductDto productDto = new ProductDto();
        productDto.setId(id);
        productDto.setName("iphone");
        return productDto;
    }
}
