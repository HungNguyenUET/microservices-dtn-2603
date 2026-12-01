package vti.dtn.product_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vti.dtn.product_service.common.entity.Product;
import vti.dtn.product_service.common.response.ProductResponse;
import vti.dtn.product_service.repository.ProductRepository;
import vti.dtn.product_service.service.ProductService;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public ProductResponse find(UUID id) {
        Optional<Product> productOpt = productRepository.findById(id);

        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            return ProductResponse.from(product);
        }

        return null;
    }

}
