package springboot.milkteamanagement.service;

import springboot.milkteamanagement.model.dto.request.ProductRequest;
import springboot.milkteamanagement.model.dto.response.ProductResponse;
import java.util.List;

public interface ProductService {
    List<ProductResponse> getAllProducts();
    ProductResponse createProduct(ProductRequest request);
    ProductResponse updateProduct(Long id, ProductRequest request);
    void deleteProduct(Long id);
}
