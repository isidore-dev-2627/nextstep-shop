package nextstep.order.domain;

import nextstep.common.domain.Money;
import nextstep.member.domain.Grade;

import java.time.LocalDate;

/**
 * 주문 금액. 할인 전 상품 금액 합계와, 할인·배송비를 반영해 가는 결제 금액을 함께 들고 다닌다.
 * 불변이며, 할인이나 배송비를 반영하면 새 주문 금액을 돌려준다.
 */
public final class OrderAmount {

    private final Money productTotal;
    private final Money payment;
    private final boolean shippingFree;

    public OrderAmount(Money productTotal, Money payment, boolean shippingFree) {
        this.productTotal = productTotal;
        this.payment = payment;
        this.shippingFree = shippingFree;
    }

    public OrderAmount(int productTotal, int payment, boolean shippingFree) {
        this(Money.of(productTotal), Money.of(payment), shippingFree);
    }

    public static OrderAmount from(Money productTotal) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public OrderAmount discountBy(Grade grade) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public OrderAmount minus(Money discount) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public OrderAmount percentOff(int percent) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public OrderAmount freeShipping() {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public boolean isProductTotalLessThan(Money money) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public OrderAmount withShippingFee(Grade grade) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public OrderAmount withSundayDiscount(LocalDate date) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public Money payment() {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }
}
