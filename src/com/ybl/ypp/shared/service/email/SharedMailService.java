package com.ybl.ypp.shared.service.email;

import com.ybl.ypp.shared.domain.CommonYPHubUser;
import io.github.jhipster.config.JHipsterProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring5.SpringTemplateEngine;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/**
 * Service for sending emails.
 * <p>
 * We use the {@link Async} annotation to send emails asynchronously.
 */
@Service
public class SharedMailService {

    private final Logger log = LoggerFactory.getLogger(SharedMailService.class);


    private JavaMailSender  javaMailSender;

    private static final String USER = "user";

    private static final String BASE_URL = "baseUrl";

    private final JHipsterProperties jHipsterProperties;

    private final MessageSource messageSource;

    private final SpringTemplateEngine templateEngine;
    public SharedMailService(JHipsterProperties jHipsterProperties,
                       MessageSource messageSource, SpringTemplateEngine templateEngine, JavaMailSender javaMailSender) {

        this.jHipsterProperties = jHipsterProperties;
        this.messageSource = messageSource;
        this.templateEngine = templateEngine;
        this.javaMailSender=javaMailSender;

    }

    @Async
    public void sendEmail(String to, String subject, String content, boolean isMultipart, boolean isHtml) {
        log.debug(
            "Send email[multipart '{}' and html '{}'] to '{}' with subject '{}' and content={}",
            isMultipart,
            isHtml,
            to,
            subject,
            content
        );

        // Prepare message using a Spring helper
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        try {
            MimeMessageHelper message = new MimeMessageHelper(mimeMessage, isMultipart, StandardCharsets.UTF_8.name());
            message.setTo(to);
            message.setFrom(jHipsterProperties.getMail().getFrom());
            message.setSubject(subject);
            message.setText(content, isHtml);
            javaMailSender.send(mimeMessage);
            log.info("Sent email to User '{}'", to);
        } catch (MailException | MessagingException e) {
            log.warn("Email could not be sent to user '{}'", to, e);
        }
    }

    @Async
    public void sendEmailFromTemplate(CommonYPHubUser user, String templateName, String titleKey) {
        Locale locale = Locale.ENGLISH;
        Context context = new Context(locale);
        context.setVariable(USER, user);
        context.setVariable(BASE_URL, jHipsterProperties.getMail().getBaseUrl());
        String content = templateEngine.process(templateName, context);
        String subject = messageSource.getMessage(titleKey, null, locale);
        sendEmail(user.getUserName(), subject, content, false, true);
    }

    @Async
    public void sendEmailFromTemplate(CommonYPHubUser user, String templateName, String titleKey,String email) {
        Locale locale = Locale.ENGLISH;
        Context context = new Context(locale);
        context.setVariable(USER, user);
        context.setVariable(BASE_URL, jHipsterProperties.getMail().getBaseUrl());
        String content = templateEngine.process(templateName, context);
        String subject = messageSource.getMessage(titleKey, null, locale);
		log.info("subject email content {}", subject, email, content);

        sendEmail(email, subject, content, false, true);
    }
    @Async
    public void sendPasswordResetMail(CommonYPHubUser user, String emailId) {
        log.info("Sending password reset email to '{}'", user.getUserName());
        sendEmailFromTemplate(user, "mail/passwordResetEmail", "email.reset.title",emailId);
    }

    @Async
    public void sendAccountLockMail(CommonYPHubUser user) {
        log.info("Sending Account Lock email to '{}'", user.getUserName());
        sendEmailFromTemplate(user, "mail/lockEmail", "email.lock.title");
    }


}
