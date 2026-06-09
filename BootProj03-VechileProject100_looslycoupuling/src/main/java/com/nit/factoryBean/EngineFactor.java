package com.nit.factoryBean;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.nit.sbeans.DieselEngine;
import com.nit.sbeans.EletricalEngine;
import com.nit.sbeans.Engine;
import com.nit.sbeans.PetrolEngine;
import com.nit.sbeans.value;
@Component
public class EngineFactor implements FactoryBean<Engine> {
	@Value("${engine.id}")
private String enggid;
	@Override
	public  Engine getObject() throws Exception {
		if (enggid.equalsIgnoreCase("pEngine"))
			return new PetrolEngine();
		else if(enggid.equalsIgnoreCase("dEngine"))
			return new DieselEngine();
		else if(enggid.equalsIgnoreCase("eEngine"))
			return new EletricalEngine();
		else
			 throw new IllegalArgumentException("Invalid id");
	}

	@Override
	public @Nullable Class<?> getObjectType() {
		// TODO Auto-generated method stub
		return Engine.class;
	}
	@Override
	public boolean isSingleton() {
		return true;
	}
	

}
