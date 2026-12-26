package nextstep.point.domain;

import nextstep.common.domain.Money;

/** 주문에 사용할 포인트. */
public record PointUsage(Point point) {

    public static final PointUsage NONE = new PointUsage(Point.ZERO);

    public PointUsage(int point) {
        this(new Point(point));
    }

    /** 사용할 포인트만큼의 금액. 1포인트는 1원이다. */
    public Money toMoney() {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }
}
