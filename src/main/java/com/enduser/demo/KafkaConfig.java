package com.enduser.demo;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

import static com.enduser.demo.AppConstants.GROUP_ID;
import static com.enduser.demo.AppConstants.LOCATION_TOPIC_UPDATE;

@Configuration
public class KafkaConfig {
    @KafkaListener(topics = LOCATION_TOPIC_UPDATE, groupId = GROUP_ID)
    public void updatedLocation(String value){
        System.out.println(value);
    }
}
