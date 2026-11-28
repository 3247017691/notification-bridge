package com.ithema.easy.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @ClassName AliyunSmsProperties.java
 * @Description TODO
 */
@Data
@ConfigurationProperties(prefix = "spring.sms")
public class AliyunSmsProperties {

 
    private String accessKeyId;

 
    private String accessKeySecret;

 
    private String endpoint;
}
