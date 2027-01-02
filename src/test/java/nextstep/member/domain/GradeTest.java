package nextstep.member.domain;

import nextstep.common.domain.Money;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class GradeTest {

    @Test
    void 일반_등급은_할인하지_않는다() {
        assertThat(Grade.NORMAL.discount(new Money(20_000))).isEqualTo(new Money(20_000));
    }

    @Test
    void 골드_등급은_5퍼센트_할인하고_원_미만은_버린다() {
        assertThat(Grade.GOLD.discount(new Money(10_001))).isEqualTo(new Money(9_500));
    }

    @Test
    void VIP_등급은_10퍼센트_할인한다() {
        assertThat(Grade.VIP.discount(new Money(20_000))).isEqualTo(new Money(18_000));
    }

    @Test
    void VIP_등급만_배송비가_면제된다() {
        assertThat(Grade.NORMAL.isShippingFree()).isFalse();
        assertThat(Grade.GOLD.isShippingFree()).isFalse();
        assertThat(Grade.VIP.isShippingFree()).isTrue();
    }
}
