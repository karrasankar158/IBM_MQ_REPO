package com.fsd.ibm_mq_springboot_integration_test;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.ibm.mq.MQMessage;
import com.ibm.mq.MQPutMessageOptions;
import com.ibm.mq.MQQueue;
import com.ibm.mq.MQQueueManager;
import com.ibm.mq.constants.CMQC;

@SpringBootApplication
public class IbmMqSpringbootIntegrationTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(IbmMqSpringbootIntegrationTestApplication.class, args);
	}
	
	@Bean
	public ApplicationRunner sendMessage() {
		return args->{
			MQQueueManager queueManager=new MQQueueManager("WELMQ");
			
			MQQueue queue=queueManager.accessQueue("wel.MQ.local", CMQC.MQOO_OUTPUT);
			
			MQMessage message=new MQMessage();
			message.format=CMQC.MQFMT_STRING;
			message.writeString("Welcome to IBM MQ with Spring boot integration videos");
			
			queue.put(message,new MQPutMessageOptions());
			
			System.out.println("Message sent successfully to IBM MQ");
			
			queue.close();
			queueManager.close();
		};
	}

}
