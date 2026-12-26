package nextstep.order.ui;

import lombok.Getter;
import nextstep.order.application.OrderResult;

@Getter
public class OrderResponse {

    private final int total;
    private final int earnedPoint;

    public OrderResponse(OrderResult result) {
        this(result.total().toInt(), result.earnedPoint().toInt());
    }

    public OrderResponse(int total, int earnedPoint) {
        this.total = total;
        this.earnedPoint = earnedPoint;
    }
}
