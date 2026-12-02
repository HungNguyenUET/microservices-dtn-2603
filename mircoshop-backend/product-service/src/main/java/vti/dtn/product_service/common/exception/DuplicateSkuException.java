package vti.dtn.product_service.common.exception;

public class DuplicateSkuException extends RuntimeException {
    public DuplicateSkuException(String sku) {
        super("SKU " + sku + " already exists");
    }
}
