package nextstep.order.infra;

import nextstep.order.application.MailGateway;
import org.springframework.stereotype.Component;

/** 실제 발송 대신 로그만 남기는 메일 통로. */
@Component
public class LogMailGateway implements MailGateway {

    @Override
    public void send(String to, String content) {
        EmailSender.send(to, content);
    }
}
