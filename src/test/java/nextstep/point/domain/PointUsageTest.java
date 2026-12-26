package nextstep.point.domain;

import nextstep.common.domain.Money;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PointUsageTest {

    @Test
    void 포인트_1포인트는_1원이다() {
        assertThat(new PointUsage(5_000).toMoney()).isEqualTo(new Money(5_000));
    }
}
