package nextstep.acceptance.support;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

/** 인수 테스트에서는 시스템 시계 대신 시나리오가 정한 주문일을 쓴다. */
@TestConfiguration
public class AcceptanceClockConfig {

    @Bean
    @Primary
    public ScenarioClock scenarioClock() {
        return new ScenarioClock();
    }
}
