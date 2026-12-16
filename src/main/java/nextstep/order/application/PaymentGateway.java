package nextstep.order.application;

/** 외부 결제 시스템으로 가는 통로. */
public interface PaymentGateway {

    void pay(String cardNo, int amount);
}
