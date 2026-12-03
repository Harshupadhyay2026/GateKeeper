package com.project.gatekeeper.gateway.event;

import com.project.gatekeeper.gateway.service.GatewayConfigurationLoader;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ConfigurationEventConsumer {

    private final GatewayConfigurationLoader configurationLoader;

    public ConfigurationEventConsumer(GatewayConfigurationLoader configurationLoader) {
        this.configurationLoader = configurationLoader;
    }

    @KafkaListener(topics = "${gateway.kafka.configuration-topic}",
            groupId = "${gateway.kafka.configuration-group}")

    public void configurationChanged(String event ){
        System.out.println("gateway configuration changed event received: " + event);

        configurationLoader.refresh();

        System.out.println("gateway configuration updated successfully");
    }
}
