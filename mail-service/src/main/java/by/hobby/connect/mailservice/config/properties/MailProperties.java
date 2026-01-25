package by.hobby.connect.mailservice.config.properties;

import lombok.Data;

@Data
public abstract class MailProperties {

    private String protocol;
    private String host;
    private Integer port;
    private String username;
    private String password;
    private Boolean auth;
    private Boolean starttls;
}
