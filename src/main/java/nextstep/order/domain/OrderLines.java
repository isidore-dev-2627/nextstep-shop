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
        return lines.stream()
                .map(OrderLine::amount)
                .reduce(Money.ZERO, Money::plus);
    }

    /** 재고가 모자란 항목이 하나라도 있으면 주문을 거절한다. */
    public void checkStock() {
        for (OrderLine line : lines) {
            if (!line.hasEnoughStock()) throw new RuntimeException("재고 부족");
        }
    }

    public void decreaseStock() {
        lines.forEach(OrderLine::decreaseStock);
    }
}
