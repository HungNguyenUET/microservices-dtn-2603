package vti.dtn.order_service.common.exception;

public class EmptyCartException extends RuntimeException {
    public EmptyCartException() {
        super("Gio hang dang trong");
    }
}
