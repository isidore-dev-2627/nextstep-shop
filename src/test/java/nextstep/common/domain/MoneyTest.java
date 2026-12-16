package nextstep.common.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MoneyTest {

    @Test
    void 금액이_같으면_같은_금액이다() {
        assertThat(Money.of(1_000)).isEqualTo(Money.of(1_000));
    }

    @Test
    void 더하고_뺀_결과는_새_금액이다() {
        Money money = Money.of(10_000);

        assertThat(money.plus(Money.of(3_000))).isEqualTo(Money.of(13_000));
        assertThat(money.minus(Money.of(3_000))).isEqualTo(Money.of(7_000));
        assertThat(money).isEqualTo(Money.of(10_000));
    }

    @Test
    void 빼서_음수가_될_수_있다() {
        assertThat(Money.of(1_000).minus(Money.of(5_000))).isEqualTo(Money.of(-4_000));
    }

    @Test
    void 개수를_곱한다() {
        assertThat(Money.of(20_000).times(3)).isEqualTo(Money.of(60_000));
    }

    @Test
    void 비율을_곱하면_원_미만은_버린다() {
        assertThat(Money.of(10_001).times(0.95)).isEqualTo(Money.of(9_500));
    }

    @Test
    void 퍼센트만큼_빼면_할인액의_원_미만은_버린다() {
        assertThat(Money.of(12_345).percentOff(10)).isEqualTo(Money.of(11_111));
    }

    @Test
    void 금액을_비교한다() {
        assertThat(Money.of(49_999).isLessThan(Money.of(50_000))).isTrue();
        assertThat(Money.of(50_000).isLessThan(Money.of(50_000))).isFalse();
    }
}
