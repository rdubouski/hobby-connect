package by.hobby.connect.mailservice.config;

import by.hobby.connect.mailservice.config.properties.BaseMailProperties;
import by.hobby.connect.mailservice.config.properties.MailProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

@Configuration
@RequiredArgsConstructor
public class MailConfig {

    private final BaseMailProperties baseMailProperties;

    private JavaMailSender buildMailSender(MailProperties mailProperties) {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost(mailProperties.getHost());
        mailSender.setPort(mailProperties.getPort());
        mailSender.setUsername(mailProperties.getUsername());
        mailSender.setPassword(mailProperties.getPassword());

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.transport.protocol", mailProperties.getProtocol());
        props.put("mail.smtp.auth", mailProperties.getAuth().toString());
        props.put("mail.smtp.starttls.enable", mailProperties.getStarttls().toString());
        return mailSender;
    }

    @Bean(name = "baseMailSender")
    public JavaMailSender baseMailSender() {
        return buildMailSender(baseMailProperties);
    }
}
