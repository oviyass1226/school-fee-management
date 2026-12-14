package com.bootlab;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.lab")
public record AppSettingsProperties(
        String environmentName,
        String supportEmail,
        int maxBatchSize
) {}
