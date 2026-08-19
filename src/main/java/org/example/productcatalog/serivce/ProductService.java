package org.example.productcatalog.serivce;

import org.example.productcatalog.dto.ProductDto;
import org.springframework.stereotype.Service;


public interface ProductService {

    public ProductDto getProudctDetailsById(Long id);
}
