package nextstep.coupon.domain;

import nextstep.member.domain.Grade;
import nextstep.order.domain.OrderAmount;

/** 쿠폰 종류마다 다른 할인 정책. 새 쿠폰 종류는 이 인터페이스를 구현하고 CouponKind에 등록한다. */
public interface CouponPolicy {

    OrderAmount applyTo(OrderAmount amount, Grade grade);

    /** 이 등급이 쓸 수 있는 쿠폰인지 검사한다. 쓸 수 없으면 주문을 거절한다. 기본은 모든 등급이 쓸 수 있다. */
    default void checkUsableBy(Grade grade) {
    }
}
