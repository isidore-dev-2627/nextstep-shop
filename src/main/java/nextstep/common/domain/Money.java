package nextstep.common.domain;

import java.util.Objects;

/** 금액. 불변이며 원 단위 정수로 다룬다. 계산 결과의 원 미만은 버린다. */
public final class Money {

    public static final Money ZERO = new Money(0);

    private final int value;

    public Money(int value) {
        this.value = value;
    }

    public Money plus(Money other) {
        return new Money(value + other.value);
    }

    public Money minus(Money other) {
        return new Money(value - other.value);
    }

    public Money times(int count) {
        return new Money(value * count);
    }

    /** 비율을 곱한다. 원 미만은 버린다. 예: 10,001원 × 0.95 = 9,500원 */
    public Money times(double ratio) {
        return new Money((int) (value * ratio));
    }

    /** 퍼센트만큼 뺀다. 할인액의 원 미만은 버린다. 예: 12,345원의 10% 할인 = 12,345 - 1,234 */
    public Money percentOff(int percent) {
        return new Money(value - value * percent / 100);
    }

    /** 퍼센트에 해당하는 금액. 원 미만은 버린다. 예: 12,345원의 10% = 1,234원 */
    public Money percent(int percent) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public boolean isLessThan(Money other) {
        return value < other.value;
    }

    public int toInt() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money money)) return false;
        return value == money.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value + "원";
    }
}
