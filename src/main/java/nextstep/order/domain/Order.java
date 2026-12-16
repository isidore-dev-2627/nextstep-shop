package nextstep.order.domain;

import nextstep.common.domain.Money;
import nextstep.coupon.domain.CouponPolicy;
import nextstep.member.domain.Grade;

import java.time.LocalDate;

/**
 * 주문. 결제 금액은 다음 순서로 계산한다.
 * 상품 금액 합계 → 등급 할인 → 쿠폰 → 배송비 → 일요일 할인
 */
public class Order {

    private final Grade grade;
    private final OrderLines lines;
    private final CouponPolicy coupon;

    public Order(Grade grade, OrderLines lines, CouponPolicy coupon) {
        this.grade = grade;
        this.lines = lines;
        this.coupon = coupon;
    }

    public Money payment(LocalDate orderDate) {
        OrderAmount discounted = OrderAmount.from(lines.productTotal()).discountBy(grade);
        return coupon.applyTo(discounted, grade)
                .withShippingFee(grade)
                .withSundayDiscount(orderDate)
                .payment();
    }
}
