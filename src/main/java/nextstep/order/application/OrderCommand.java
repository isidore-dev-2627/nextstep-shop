package nextstep.order.application;

import java.util.List;

/** 주문 요청. 쿠폰 코드가 null이면 쿠폰 없이 주문한다. */
public record OrderCommand(Long memberId, List<Long> productIds, List<Integer> quantities, String couponCode) {
}
