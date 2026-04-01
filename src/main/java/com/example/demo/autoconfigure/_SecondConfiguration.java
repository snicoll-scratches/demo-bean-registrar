package com.example.demo.autoconfigure;

import com.example.demo.HelloService;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import org.springframework.beans.factory.BeanRegistrar;
import org.springframework.beans.factory.BeanRegistry;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Import;
import org.springframework.core.env.Environment;

@AutoConfiguration(after = HelloAutoConfiguration.class)
@Import(_SecondConfiguration.SecondBeanRegistrar.class)
public class _SecondConfiguration {

	static class SecondBeanRegistrar implements BeanRegistrar {

		private static final Log logger = LogFactory.getLog(SecondBeanRegistrar.class);

		@Override
		public void register(BeanRegistry registry, Environment env) {
			logger.info("Checking if we Should we register a String bean");
			if (registry.containsBean(HelloService.class)) {
				logger.info("Hello Service found, registering a String bean");
				registry.registerBean(String.class,
						(customizer) -> customizer.supplier((ctx) -> "Hello World"));
			}
		}
	}

}
