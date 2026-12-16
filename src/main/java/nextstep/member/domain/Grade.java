package nextstep.member.domain;

import nextstep.common.domain.Money;

/** 회원 등급. 등급마다 할인율과 배송비 면제 여부가 정해져 있다. */
public enum Grade {
    NORMAL,
    GOLD,
    VIP;

    /** 등급 할인을 적용한 금액. 원 미만은 버린다. */
    public Money discount(Money money) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public boolean isShippingFree() {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }
}
