package nextstep.order.domain;

import nextstep.common.domain.Money;
import nextstep.common.domain.Quantity;
import nextstep.product.domain.Product;

/** 주문 항목: 어떤 상품을 몇 개 사는지. */
public class OrderLine {

    private final Product product;
    private final Quantity quantity;

    public OrderLine(Product product, int quantity) {
        this(product, new Quantity(quantity));
    }

    public OrderLine(Product product, Quantity quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Money amount() {
        return product.priceOf(quantity);
    }

    public boolean hasEnoughStock() {
        return product.hasStock(quantity);
    }

    public void decreaseStock() {
        product.decreaseStock(quantity);
    }
}
