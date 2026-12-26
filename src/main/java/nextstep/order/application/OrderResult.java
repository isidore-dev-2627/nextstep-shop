package nextstep.order.application;

import nextstep.common.domain.Money;
import nextstep.point.domain.Point;

/** 주문 결과. 결제 금액과 이번 주문으로 적립한 포인트. */
public record OrderResult(Money total, Point earnedPoint) {
}
