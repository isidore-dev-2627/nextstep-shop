package nextstep.order.domain;

import nextstep.common.domain.Money;
import nextstep.common.domain.Quantity;
import nextstep.product.domain.Product;

/** 주문 항목: 얼마짜리 상품을 몇 개 사는지. */
public class OrderLine {

    private final Money price;
    private final Quantity quantity;

    public OrderLine(Product product, int quantity) {
        this(product, new Quantity(quantity));
    }

    public OrderLine(Product product, Quantity quantity) {
        this(product.price(), quantity);
    }

    public OrderLine(int price, int quantity) {
        this(new Money(price), new Quantity(quantity));
    }

    public OrderLine(Money price, Quantity quantity) {
        this.price = price;
        this.quantity = quantity;
    }

    /** 상품 가격 × 수량. */
    public Money amount() {
        return price.times(quantity.value());
    }
}
