package aop1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@EnableAspectJAutoProxy
public class AppCtx {
	
	@Bean
	public SimpleService simpleSevice() {
		return new SimpleService();
	}
	
	@Bean
	public SimpleLoggingAspect simpleLoggingAsepct() {
		return new SimpleLoggingAspect();
	}

}
