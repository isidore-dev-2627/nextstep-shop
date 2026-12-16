package nextstep.order.domain;

import nextstep.common.domain.Money;

import java.util.List;

/** 한 주문에 담긴 주문 항목들. */
public class OrderLines {

    private final List<OrderLine> lines;

    public OrderLines(List<OrderLine> lines) {
        this.lines = List.copyOf(lines);
    }

    /** 할인 전 상품 금액 합계: 상품 가격 × 수량의 합. */
    public Money productTotal() {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    /** 재고가 모자란 항목이 하나라도 있으면 주문을 거절한다. */
    public void checkStock() {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public void decreaseStock() {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }
}
