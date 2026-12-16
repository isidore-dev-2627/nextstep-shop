package nextstep.order.domain;

import nextstep.common.domain.Money;
import nextstep.product.domain.Product;

/** 주문 항목: 어떤 상품을 몇 개 사는지. */
public class OrderLine {

    private final Product product;
    private final Quantity quantity;

    public OrderLine(Product product, Quantity quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public OrderLine(Product product, int quantity) {
        this(product, Quantity.of(quantity));
    }

    public Money amount() {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public boolean hasEnoughStock() {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public void decreaseStock() {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }
}
