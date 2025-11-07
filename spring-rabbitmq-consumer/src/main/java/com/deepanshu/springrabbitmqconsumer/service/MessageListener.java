package com.deepanshu.springrabbitmqconsumer.service;

import com.deepanshu.springrabbitmqconsumer.config.MQConfig;
import com.deepanshu.springrabbitmqconsumer.payload.CustomMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageListener {

    private static Logger logger=LoggerFactory.getLogger(MessageListener.class);

    @RabbitListener(queues = MQConfig.QUEUE)
    public void listener(CustomMessage customMessage){
        //System.out.println(customMessage);
        logger.info(String.format("Message Recieved=>"+customMessage.toString()));
    }
}
