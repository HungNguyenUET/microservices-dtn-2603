package vti.dtn.product_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vti.dtn.product_service.common.entity.Product;
import vti.dtn.product_service.common.exception.DuplicateSkuException;
import vti.dtn.product_service.common.exception.ProductNotFoundException;
import vti.dtn.product_service.common.request.ProductRequest;
import vti.dtn.product_service.common.response.PageResponse;
import vti.dtn.product_service.common.response.ProductResponse;
import vti.dtn.product_service.repository.ProductRepository;
import vti.dtn.product_service.service.ProductService;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> search(String keyword, int page, int size) {
        Page<Product> productPage = productRepository.findByActiveTrueAndNameContainingIgnoreCase(keyword,
                PageRequest.of(page, size, Sort.by("name")));
        return PageResponse.from(productPage.map(ProductResponse::from));
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse find(UUID id) {
        return ProductResponse.from(getProduct(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> findByIds(List<UUID> ids) {
        return productRepository.findAllById(ids).stream()
                .map(ProductResponse::from)
                .toList();
    }

    @Override
    @Transactional
    public ProductResponse create(ProductRequest request) {
        if (productRepository.existsBySku(request.sku())) {
            throw new DuplicateSkuException(request.sku());
        }

        Instant now = Instant.now();
        Product product = new Product();
        product.setId(UUID.randomUUID());
        product.setSku(request.sku());
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setCategory(request.category());
        product.setActive(true);
        product.setCreatedAt(now);
        product.setUpdatedAt(now);

        return ProductResponse.from(productRepository.save(product));
    }

    @Override
    @Transactional
    public ProductResponse update(UUID id, ProductRequest request) {
        // SKU la dinh danh nghiep vu -> khong cho doi khi update
        Product product = getProduct(id);
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setCategory(request.category());
        product.setUpdatedAt(Instant.now());

        return ProductResponse.from(product);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        // Xoa mem: don hang cu van tham chieu duoc toi san pham
        Product product = getProduct(id);
        product.setActive(false);
        product.setUpdatedAt(Instant.now());
    }

    private Product getProduct(UUID id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

}
