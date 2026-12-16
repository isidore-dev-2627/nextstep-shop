package nextstep.order.application;

import lombok.RequiredArgsConstructor;
import nextstep.common.domain.BusinessRuleException;
import nextstep.common.domain.Money;
import nextstep.coupon.domain.Coupon;
import nextstep.coupon.infra.CouponRepository;
import nextstep.member.domain.Member;
import nextstep.member.infra.MemberRepository;
import nextstep.order.domain.OrderLine;
import nextstep.order.domain.OrderLines;
import nextstep.product.infra.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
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
        OrderLines orderLines = orderLines(productIds, quantities);
        orderLines.checkStock();
        Money productTotal = orderLines.productTotal();
        Money total = productTotal;
        boolean freeShipping = false;
        total = member.getGrade().discount(total);

        if (couponCode != null) {
            Coupon c = couponRepository.findByCode(couponCode);
            if (c.getType() == 1) total = total.minus(Money.of(c.getAmount()));
            else if (c.getType() == 2) total = total.percentOff(c.getRate());
            else if (c.getType() == 3) {   // 무료 배송
                if (member.getGrade().isShippingFree())
                    throw new BusinessRuleException("VIP 회원은 무료 배송 쿠폰을 사용할 수 없습니다.");
                if (!productTotal.isLessThan(Money.of(10000))) freeShipping = true;
            }
        }
        if (total.isLessThan(Money.of(50000)) && !member.getGrade().isShippingFree() && !freeShipping)
            total = total.plus(Money.of(3000));
        if (LocalDate.now(clock).getDayOfWeek() == DayOfWeek.SUNDAY) total = total.minus(Money.of(1000));

        paymentGateway.pay(member.getCardNo(), total.toInt());
        orderLines.decreaseStock();
        mailGateway.send(member.getEmail(), "주문 완료: " + total.toInt());
        return total.toInt();
    }

    private OrderLines orderLines(List<Long> productIds, List<Integer> quantities) {
        List<OrderLine> lines = new ArrayList<>();
        for (int i = 0; i < productIds.size(); i++) {
            lines.add(new OrderLine(productRepository.findById(productIds.get(i)), quantities.get(i)));
        }
        return new OrderLines(lines);
    }
}
