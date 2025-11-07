package com.deepanshu.springrabbitmqproducer.controller;

import com.deepanshu.springrabbitmqproducer.config.MQConfig;
import com.deepanshu.springrabbitmqproducer.payload.CustomMessage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.UUID;

@RequestMapping("/api/message")
@RestController
public class MessageController {
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @PostMapping("/publish")
    public String publishMessage(@RequestBody CustomMessage customMessage){
        customMessage.setMessageId(UUID.randomUUID().toString());
        customMessage.setMessageDate(new Date());
        rabbitTemplate.convertAndSend(
                MQConfig.QUEUE,
                MQConfig.ROUTING_KEY,
                customMessage
        );
        return "message published";

    }
}
