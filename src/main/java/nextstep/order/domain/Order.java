package nextstep.order.domain;

import nextstep.common.domain.Money;
import nextstep.coupon.domain.CouponPolicy;
import nextstep.member.domain.Grade;
import nextstep.point.domain.Point;
import nextstep.point.domain.PointUsage;

import java.time.LocalDate;

/**
 * 주문. 결제 금액은 다음 순서로 계산한다.
 * 상품 금액 합계 → 등급 할인 → 쿠폰 → 배송비 → 일요일 할인 → 포인트 사용
 * 적립 포인트는 결제 금액에서 배송비를 뺀 금액에 등급별 적립률을 곱한다. 포인트로 결제한 금액은 적립하지 않는다.
 */
public class Order {

    private final Grade grade;
    private final OrderLines lines;
    private final CouponPolicy coupon;
    private final PointUsage pointUsage;

    /** 포인트를 사용하지 않는 주문. */
    public Order(Grade grade, OrderLines lines, CouponPolicy coupon) {
        this(grade, lines, coupon, PointUsage.NONE);
    }

    /** 등급이 쓸 수 없는 쿠폰이면 주문을 만들 수 없다. 예: VIP 회원 + 무료 배송 쿠폰 */
    public Order(Grade grade, OrderLines lines, CouponPolicy coupon, PointUsage pointUsage) {
        coupon.checkUsableBy(grade);
        this.grade = grade;
        this.lines = lines;
        this.coupon = coupon;
        this.pointUsage = pointUsage;
    }

    public Money payment(LocalDate orderDate) {
        return amount(orderDate).payment();
    }

    public Point earnedPoint(LocalDate orderDate) {
        return grade.earn(amount(orderDate).pointEarnableAmount());
    }

    /** 포인트 적립 대상 금액: 결제 금액에서 배송비를 뺀 금액. 포인트로 결제한 금액은 들어가지 않는다. */
    public Money pointEarnableAmount(LocalDate orderDate) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    private OrderAmount amount(LocalDate orderDate) {
        OrderAmount discounted = new OrderAmount(lines.productTotal()).discountBy(grade);
        return coupon.applyTo(discounted, grade)
                .withShippingFee(grade)
                .withSundayDiscount(orderDate)
                .usePoint(pointUsage);
    }
}
