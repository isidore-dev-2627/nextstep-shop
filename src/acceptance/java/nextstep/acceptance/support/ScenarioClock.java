package nextstep.acceptance.support;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

/**
 * 인수 테스트에서 주문일을 정하는 시계. 애플리케이션의 Clock 빈을 대신한다.
 * 실행하는 날과 관계없이 같은 결과가 나오도록 시나리오마다 기준 주의 수요일로 되돌린다.
 */
public class ScenarioClock extends Clock {

    /** 기준 주: 2026-12-14(월) ~ 2026-12-20(일) */
    private static final LocalDate 기준_월요일 = LocalDate.of(2026, 12, 14);
    private static final ZoneId ZONE = ZoneId.of("Asia/Seoul");

    private volatile Instant instant;

    public ScenarioClock() {
        초기화한다();
    }

    public void 초기화한다() {
        요일로_바꾼다(DayOfWeek.WEDNESDAY);
    }

    public void 요일로_바꾼다(DayOfWeek 요일) {
        LocalDate date = 기준_월요일.plusDays(요일.getValue() - 1L);
        this.instant = date.atTime(12, 0).atZone(ZONE).toInstant();
    }

    @Override
    public ZoneId getZone() {
        return ZONE;
    }

    @Override
    public Clock withZone(ZoneId zone) {
        return Clock.fixed(instant, zone);
    }

    @Override
    public Instant instant() {
        return instant;
    }
}
