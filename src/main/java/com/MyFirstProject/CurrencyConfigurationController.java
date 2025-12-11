package com.MyFirstProject;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CurrencyConfigurationController {
	
	@Autowired  // spring boot create the bin CurrencyServiceConfiguration for @Component used in CurrencyServiceConfiguration.java
				 // and we are autoWiring the bin here. for that we need to written it as a response which we write below.
	private CurrencyServiceConfiguration configuration;
	
	@RequestMapping("/currency-configuration")
	public CurrencyServiceConfiguration retriveAllCourses(){  
		return configuration;
	}
 
}

