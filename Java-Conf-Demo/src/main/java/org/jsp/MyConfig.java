package org.jsp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

//@ComponentScan("org.jsp")
//@Configuration
public class MyConfig {

	@Bean
	public Bike m1() {
		return new Bike();
	}

	@Bean
	public Car m2() {
		return new Car();
	}
}
