package nextstep.fake;

import nextstep.order.application.PaymentGateway;

import java.util.ArrayList;
import java.util.List;

/** 결제 요청을 실제로 보내지 않고 기록만 한다. */
public class FakePaymentGateway implements PaymentGateway {

    private final List<Payment> payments = new ArrayList<>();

    @Override
    public void pay(String cardNo, int amount) {
        payments.add(new Payment(cardNo, amount));
    }

    public List<Payment> payments() {
        return List.copyOf(payments);
    }

    public record Payment(String cardNo, int amount) {
    }
}
