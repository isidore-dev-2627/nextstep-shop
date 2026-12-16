package nextstep.common.domain;

/** 금액. 불변이며 원 단위 정수로 다룬다. 계산 결과의 원 미만은 버린다. */
public final class Money {

    public static final Money ZERO = null;

    public static Money of(int value) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public Money plus(Money other) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public Money minus(Money other) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public Money times(int count) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public Money times(double ratio) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public Money percentOff(int percent) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public boolean isLessThan(Money other) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public int toInt() {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }
}
