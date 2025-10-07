package com.example.demo;

import java.util.Timer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.micrometer.prometheus.PrometheusConfig;
import io.micrometer.prometheus.PrometheusMeterRegistry;

@SpringBootApplication
public class AssignmentTestingApplication {

	public static void main(String[] args) {
		SpringApplication.run(AssignmentTestingApplication.class, args);
		 PrometheusMeterRegistry registry = new PrometheusMeterRegistry(PrometheusConfig.DEFAULT);
	       Timer timer = (Timer) registry.timer("application.process.time");
	((io.micrometer.core.instrument.Timer) timer).record(()->{
	 // Code to measure
	   for (int i = 0; i < 1000000; i++) {
	       Math.sqrt(i);
	   }
	});
	System.out.println(registry.scrape());
	}

}
