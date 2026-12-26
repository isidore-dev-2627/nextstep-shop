package nextstep.order.domain;

import nextstep.common.domain.Money;
import nextstep.coupon.domain.CouponPolicy;
import nextstep.member.domain.Grade;
import nextstep.point.domain.Point;

import java.time.LocalDate;

/**
 * 주문. 결제 금액은 다음 순서로 계산한다.
 * 상품 금액 합계 → 등급 할인 → 쿠폰 → 배송비 → 일요일 할인
 * 적립 포인트는 결제 금액에서 배송비를 뺀 금액에 등급별 적립률을 곱한다.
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
        return amount(orderDate).payment();
    }

    public Point earnedPoint(LocalDate orderDate) {
        return grade.earn(amount(orderDate).pointEarnableAmount());
    }

    private OrderAmount amount(LocalDate orderDate) {
        OrderAmount discounted = new OrderAmount(lines.productTotal()).discountBy(grade);
        return coupon.applyTo(discounted, grade)
                .withShippingFee(grade)
                .withSundayDiscount(orderDate);
    }
}
