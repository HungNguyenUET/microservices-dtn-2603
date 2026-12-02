package vti.dtn.product_service.service;

import vti.dtn.product_service.common.request.ProductRequest;
import vti.dtn.product_service.common.response.PageResponse;
import vti.dtn.product_service.common.response.ProductResponse;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    PageResponse<ProductResponse> search(String keyword, int page, int size);

    ProductResponse find(UUID id);

    List<ProductResponse> findByIds(List<UUID> ids);

    ProductResponse create(ProductRequest request);

    ProductResponse update(UUID id, ProductRequest request);

    void delete(UUID id);
}
