package com.nit.cfgs;
import java.util.Locale;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
@Configuration
public class AppConfig {
	@Bean(name="messageSource")//messageSource is the fixed bean id
	public ResourceBundleMessageSource createRBMS() {
		ResourceBundleMessageSource source=new ResourceBundleMessageSource();
		source.setBasename("com/nit/commons/App");
	    source.setDefaultLocale(new Locale("te", "TE"));//here iam setting default language as telugu so we want set telugu we want to right  extra one linecode  
		return source;
		
	}

}
