package com.ithema.easy.config;

import com.aliyun.dysmsapi20170525.Client;
import com.aliyun.teaopenapi.models.Config;
import com.ithema.easy.utils.ExceptionsUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;





@Slf4j
@Configuration
@EnableConfigurationProperties(value = AliyunSmsProperties.class)
public class AliyunSmsConfig {

    @Autowired
    AliyunSmsProperties aliyunSmsProperties;





    @Bean
    public Client queryClient(){
        Config config = new Config()
 
            .setAccessKeyId(aliyunSmsProperties.getAccessKeyId())
 
            .setAccessKeySecret(aliyunSmsProperties.getAccessKeySecret());
 
        config.endpoint = aliyunSmsProperties.getEndpoint();
        try {
            return new Client(config);
        } catch (Exception e) {
            log.error("-Alexon.SMSOtherOrganiser{}", ExceptionsUtil.getStackTraceAsString(e));
            return null;
        }
    }
}
