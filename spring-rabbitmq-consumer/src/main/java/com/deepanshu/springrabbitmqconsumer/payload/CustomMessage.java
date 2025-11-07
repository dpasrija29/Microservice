package com.deepanshu.springrabbitmqconsumer.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class CustomMessage {

    private String messageId;
    private String message;
    private Date messageDate;


}
