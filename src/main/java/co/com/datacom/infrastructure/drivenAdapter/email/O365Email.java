package co.com.datacom.infrastructure.drivenAdapter.email;

import co.com.datacom.domain.models.gateway.EmailGateway;
import com.azure.identity.ClientSecretCredential;
import com.azure.identity.ClientSecretCredentialBuilder;
import com.microsoft.graph.authentication.TokenCredentialAuthProvider;
import com.microsoft.graph.models.*;
import com.microsoft.graph.requests.GraphServiceClient;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

@Service
@ConditionalOnExpression(
        "'${client-id:}' != '' && '${client-secret:}' != '' && '${tenant-id:}' != ''")
public class O365Email implements EmailGateway {
    @Value("${client-id}")
    private String clientId;

    @Value("${client-secret}")
    private String clientSecret;

    @Value("${tenant-id}")
    private String tenantId;

    @Override
    public void sendEmail(List<String> to, String subject, String messageBody) {
        final ClientSecretCredential clientSecretCredential = new ClientSecretCredentialBuilder()
                .clientId(clientId)
                .clientSecret(clientSecret)
                .tenantId(tenantId)
                .build();

        List<String> scopes = new ArrayList<>();
        scopes.add("https://graph.microsoft.com/.default");

        final TokenCredentialAuthProvider tokenCredentialAuthProvider = new TokenCredentialAuthProvider(scopes, clientSecretCredential);
        final GraphServiceClient graphServiceClient =
                GraphServiceClient
                        .builder()
                        .authenticationProvider(tokenCredentialAuthProvider)
                        .buildClient();

        Message message = new Message();
        message.subject = subject;
        ItemBody body = new ItemBody();
        body.contentType = BodyType.HTML;

        body.content = getReportHtml(messageBody); //getReportHtml method returns html string
        message.body = body;

        LinkedList<Recipient> toRecipientsList = new LinkedList<Recipient>();
        to.forEach(userEmail -> {
            Recipient toRecipients = new Recipient();
            EmailAddress emailAddress = new EmailAddress();
            emailAddress.address = userEmail;
            toRecipients.emailAddress = emailAddress;
            toRecipientsList.add(toRecipients);
        });

        message.toRecipients = toRecipientsList;

        /*LinkedList<Recipient> ccRecipientsList = new LinkedList<Recipient>();
        Recipient ccRecipients = new Recipient();
        EmailAddress emailAddress1 = new EmailAddress();
        emailAddress1.address = "sistemas@fodc.org.co";
        ccRecipients.emailAddress = emailAddress1;
        ccRecipientsList.add(ccRecipients);
        message.ccRecipients = ccRecipientsList;*/

        graphServiceClient.users("sistemas@fodc.org.co")
                .sendMail(UserSendMailParameterSet
                        .newBuilder()
                        .withMessage(message)
                        .withSaveToSentItems(true)
                        .build())
                .buildRequest()
                .post();

    }


    private String getReportHtml(String messageBodySender) {

        StringBuilder htmlReport = new StringBuilder("<!DOCTYPE html>\n" +
                "<html>\n" +
                "<style>\n" +
                "table, th, td {\n" +
                "  border:1px solid black;\n" +
                "}\n" +
                "\n" +
                "p.note {\n" +
                "\tcolor:red;\n" +
                "    text-align: center;\n" +
                "font-size: 85%\n" +
                "}\n" +
                "</style>\n" +
                "<body>\n" +
                "\n" +
                "<p>Hola,</p>\n" +
                "<p>");

        htmlReport.append(messageBodySender + "</p>\n");

        htmlReport.append("<p>Gracias por la atención, <br> Abastecimiento - FODC</p>\n");
        htmlReport.append("<br>\n" +
                "<p class=\"note\"><strong>Este es un mensaje automático. Por favor no responda a este email.</p>\n");
        htmlReport.append("</body>\n" +
                "</html>");
        return htmlReport.toString();
    }

}
