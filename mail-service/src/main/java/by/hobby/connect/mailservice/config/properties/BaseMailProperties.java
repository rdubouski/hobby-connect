package by.hobby.connect.mailservice.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix = "spring.mail.base")
@Component
public class BaseMailProperties extends MailProperties {
}
