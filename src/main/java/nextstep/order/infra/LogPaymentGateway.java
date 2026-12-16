package nextstep.order.infra;

import nextstep.order.application.PaymentGateway;
import org.springframework.stereotype.Component;

/** 실제 결제 대신 로그만 남기는 결제 통로. */
@Component
public class LogPaymentGateway implements PaymentGateway {

    @Override
    public void pay(String cardNo, int amount) {
        PaymentClient.pay(cardNo, amount);
    }
}
