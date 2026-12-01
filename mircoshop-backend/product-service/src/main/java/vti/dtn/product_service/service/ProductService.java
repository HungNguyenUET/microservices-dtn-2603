package vti.dtn.product_service.service;

import vti.dtn.product_service.common.response.ProductResponse;

import java.util.UUID;

public interface ProductService {
    ProductResponse find(UUID id);
}
