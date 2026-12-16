package nextstep.order.domain;

/** 주문 수량. */
public record Quantity(int value) {

    public static Quantity of(int value) {
        return new Quantity(value);
    }
}
