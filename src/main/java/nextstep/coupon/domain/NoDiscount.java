package nextstep.coupon.domain;

import nextstep.member.domain.Grade;
import nextstep.order.domain.OrderAmount;

/** 알 수 없는 쿠폰 종류: 주문 금액에 영향을 주지 않는다. */
public record NoDiscount() implements CouponPolicy {

    @Override
    public OrderAmount applyTo(OrderAmount amount, Grade grade) {
        return amount;
    }
}
