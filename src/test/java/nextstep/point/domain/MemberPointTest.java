package nextstep.point.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MemberPointTest {

    private static final Long MEMBER_ID = 1L;

    @Test
    void 처음에는_보유_포인트가_0이다() {
        assertThat(new MemberPoint(MEMBER_ID).getPoint()).isEqualTo(Point.ZERO);
    }

    @Test
    void 적립하면_보유_포인트가_늘어난다() {
        MemberPoint memberPoint = new MemberPoint(MEMBER_ID, new Point(1_000));

        memberPoint.earn(new Point(300));

        assertThat(memberPoint.getPoint()).isEqualTo(new Point(1_300));
    }
}
