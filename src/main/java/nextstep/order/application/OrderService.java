package nextstep.order.application;

import lombok.RequiredArgsConstructor;
import nextstep.common.domain.BusinessRuleException;
import nextstep.common.domain.Money;
import nextstep.coupon.domain.Coupon;
import nextstep.coupon.infra.CouponRepository;
import nextstep.member.domain.Member;
import nextstep.member.infra.MemberRepository;
import nextstep.product.domain.Product;
import nextstep.product.infra.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderService {

    private final MemberRepository memberRepository;
    private final ProductRepository productRepository;
    private final CouponRepository couponRepository;
    private final PaymentGateway paymentGateway;
    private final MailGateway mailGateway;
    private final Clock clock;

    public int order(Long memberId, List<Long> productIds, List<Integer> quantities, String couponCode) {
        Member member = memberRepository.findById(memberId).orElseThrow();
        Money total = Money.ZERO;
        for (int i = 0; i < productIds.size(); i++) {
            Product p = productRepository.findById(productIds.get(i));
            if (p.getStock() < quantities.get(i)) throw new RuntimeException("재고 부족");
            total = total.plus(Money.of(p.getPrice()).times(quantities.get(i)));
        }
        Money productTotal = total;   // 할인 전 상품 금액 합계
        boolean freeShipping = false;
        if (member.getGrade().name().equals("VIP")) total = total.times(0.9);
        else if (member.getGrade().name().equals("GOLD")) total = total.times(0.95);

        if (couponCode != null) {
            Coupon c = couponRepository.findByCode(couponCode);
            if (c.getType() == 1) total = total.minus(Money.of(c.getAmount()));
            else if (c.getType() == 2) total = total.percentOff(c.getRate());
            else if (c.getType() == 3) {   // 무료 배송
                if (member.getGrade().name().equals("VIP"))
                    throw new BusinessRuleException("VIP 회원은 무료 배송 쿠폰을 사용할 수 없습니다.");
                if (!productTotal.isLessThan(Money.of(10000))) freeShipping = true;
            }
        }
        if (total.isLessThan(Money.of(50000)) && !member.getGrade().name().equals("VIP") && !freeShipping)
            total = total.plus(Money.of(3000));
        if (LocalDate.now(clock).getDayOfWeek() == DayOfWeek.SUNDAY) total = total.minus(Money.of(1000));

        paymentGateway.pay(member.getCardNo(), total.toInt());
        for (int i = 0; i < productIds.size(); i++) {   // 재고 차감
            Product p = productRepository.findById(productIds.get(i));
            p.setStock(p.getStock() - quantities.get(i));
        }
        mailGateway.send(member.getEmail(), "주문 완료: " + total.toInt());
        return total.toInt();
    }
}
