package nextstep.common.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MoneyTest {

    @Test
    void 금액이_같으면_같은_금액이다() {
        assertThat(new Money(1_000)).isEqualTo(new Money(1_000));
    }

    @Test
    void 더하고_뺀_결과는_새_금액이다() {
        Money money = new Money(10_000);

        assertThat(money.plus(new Money(3_000))).isEqualTo(new Money(13_000));
        assertThat(money.minus(new Money(3_000))).isEqualTo(new Money(7_000));
        assertThat(money).isEqualTo(new Money(10_000));
    }

    @Test
    void 빼서_음수가_될_수_있다() {
        assertThat(new Money(1_000).minus(new Money(5_000))).isEqualTo(new Money(-4_000));
    }

    @Test
    void 개수를_곱한다() {
        assertThat(new Money(20_000).times(3)).isEqualTo(new Money(60_000));
    }

    @Test
    void 비율을_곱하면_원_미만은_버린다() {
        assertThat(new Money(10_001).times(0.95)).isEqualTo(new Money(9_500));
    }

    @Test
    void 퍼센트에_해당하는_금액의_원_미만은_버린다() {
        assertThat(new Money(12_345).percent(10)).isEqualTo(new Money(1_234));
    }

    @Test
    void 두_금액_중_작은_금액을_고른다() {
        assertThat(new Money(3_000).min(new Money(5_000))).isEqualTo(new Money(3_000));
        assertThat(new Money(5_000).min(new Money(3_000))).isEqualTo(new Money(3_000));
    }

    @Test
    void 금액을_비교한다() {
        assertThat(new Money(49_999).isLessThan(new Money(50_000))).isTrue();
        assertThat(new Money(50_000).isLessThan(new Money(50_000))).isFalse();
    }
}
