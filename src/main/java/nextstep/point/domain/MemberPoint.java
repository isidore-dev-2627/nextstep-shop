package nextstep.point.domain;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

/** 회원의 보유 포인트. 회원마다 하나다. */
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MemberPoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long memberId;

    @Convert(converter = PointConverter.class)
    private Point point;

    /** 포인트가 없는 회원. */
    public MemberPoint(Long memberId) {
        this(memberId, Point.ZERO);
    }

    public MemberPoint(Long memberId, Point point) {
        this.memberId = memberId;
        this.point = point;
    }

    public void use(PointUsage usage) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    public void earn(Point earned) {
        this.point = point.plus(earned);
    }
}
