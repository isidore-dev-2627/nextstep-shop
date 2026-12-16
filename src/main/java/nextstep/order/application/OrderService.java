package nextstep.order.application;

import lombok.RequiredArgsConstructor;
import nextstep.common.domain.BusinessRuleException;
import nextstep.common.domain.Money;
import nextstep.coupon.domain.Coupon;
import nextstep.coupon.infra.CouponRepository;
import nextstep.member.domain.Member;
import nextstep.member.infra.MemberRepository;
import nextstep.order.domain.OrderAmount;
import nextstep.order.domain.OrderLine;
import nextstep.order.domain.OrderLines;
import nextstep.product.infra.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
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
        OrderAmount amount = OrderAmount.from(orderLines.productTotal())
                .discountBy(member.getGrade());

        if (couponCode != null) {
            Coupon c = couponRepository.findByCode(couponCode);
            if (c.getType() == 1) amount = amount.minus(Money.of(c.getAmount()));
            else if (c.getType() == 2) amount = amount.percentOff(c.getRate());
            else if (c.getType() == 3) {   // 무료 배송
                if (member.getGrade().isShippingFree())
                    throw new BusinessRuleException("VIP 회원은 무료 배송 쿠폰을 사용할 수 없습니다.");
                if (!amount.isProductTotalLessThan(Money.of(10000))) amount = amount.freeShipping();
            }
        }
        Money total = amount
                .withShippingFee(member.getGrade())
                .withSundayDiscount(LocalDate.now(clock))
                .payment();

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
