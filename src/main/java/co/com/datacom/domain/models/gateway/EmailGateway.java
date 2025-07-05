package co.com.datacom.domain.models.gateway;

import java.util.List;

public interface EmailGateway {
    void sendEmail(List<String> to, String subject, String messageBody);
}
