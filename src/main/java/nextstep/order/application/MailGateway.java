package nextstep.order.application;

/** 메일 발송 시스템으로 가는 통로. */
public interface MailGateway {

    void send(String to, String content);
}
