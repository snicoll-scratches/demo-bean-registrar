package com.example.demo.autoconfigure;

import com.example.demo.HelloService;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import org.springframework.beans.factory.BeanRegistrar;
import org.springframework.beans.factory.BeanRegistry;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.core.env.Environment;

@AutoConfiguration
@Import(HelloAutoConfiguration.HelloBeanRegistrar.class)
public class HelloAutoConfiguration {

	private static final Log logger = LogFactory.getLog(HelloAutoConfiguration.class);

	@Bean
	@ConditionalOnMissingBean
	HelloService helloService() {
		logger.info("Creating a hello service bean");
		return System.out::println;
	}

	static class HelloBeanRegistrar implements BeanRegistrar {

		private static final Log logger = LogFactory.getLog(HelloBeanRegistrar.class);

		@Override
		public void register(BeanRegistry registry, Environment env) {
			logger.info("Checking if HelloService should be registered");
			if (!registry.containsBean(HelloService.class)) {
				logger.info("Hello Service not found programmatically, registering one");
				registry.registerBean(HelloService.class, (customizer) -> customizer.supplier((context) -> (msg) -> System.out.println("Overridden: " + msg)));
			}
		}
	}

}
