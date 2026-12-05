package vti.dtn.order_service.service;

import vti.dtn.order_service.client.ProductClient.ProductInfo;
import vti.dtn.order_service.common.entity.cart.CartItem;
import vti.dtn.order_service.common.response.CartResponse;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface CartService {
    CartResponse view(String userId);

    void add(String userId, UUID productId, int quantity);

    void update(String userId, UUID productId, int quantity);

    void remove(String userId, UUID productId);

    void clear(String userId);

    /** Cac dong trong gio (entity) - dung khi dat hang. */
    List<CartItem> getItems(String userId);

    /** Lay thong tin san pham tu product-service trong 1 request, key = productId. */
    Map<UUID, ProductInfo> loadProducts(List<CartItem> items);
}
