package nextstep.fake;

import nextstep.order.application.MailGateway;

import java.util.ArrayList;
import java.util.List;

/** 메일을 실제로 보내지 않고 기록만 한다. */
public class FakeMailGateway implements MailGateway {

    private final List<Mail> mails = new ArrayList<>();

    @Override
    public void send(String to, String content) {
        mails.add(new Mail(to, content));
    }

    public List<Mail> mails() {
        return List.copyOf(mails);
    }

    public record Mail(String to, String content) {
    }
}
