package nextstep.coupon.application;

import lombok.RequiredArgsConstructor;
import nextstep.coupon.domain.Coupon;
import nextstep.coupon.infra.CouponRepository;
import nextstep.order.application.CouponPolicies;
import nextstep.order.domain.CouponPolicy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class CouponService implements CouponPolicies {

    private final CouponRepository couponRepository;

    @Transactional
    public String register(String code, int type, int amount, int rate) {
        return couponRepository.save(new Coupon(code, type, amount, rate)).getCode();
    }

    public Coupon find(String code) {
        return couponRepository.findByCode(code);
    }

    @Override
    public CouponPolicy policyOf(String couponCode) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }
}
