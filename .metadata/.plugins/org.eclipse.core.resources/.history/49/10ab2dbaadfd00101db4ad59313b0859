package com.nit.factory;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.nit.sbeans.DieselEngine;
import com.nit.sbeans.EletricEngine;
import com.nit.sbeans.IEngine;
import com.nit.sbeans.PetrolEngine;
@Component("eFactory")
public class EngineFactory implements FactoryBean<IEngine> {
	@Value("${engine.type}")
      private String type;
	@Override
	public IEngine getObject() throws Exception {
		System.out.println("EngineFactory.getObject");
		switch(type){
			case"petrol":
				return new PetrolEngine();
			case"diesel":
				return new DieselEngine();
			case"eletric":
				return new EletricEngine();
			default:
				throw new Exception("invalid engine type");
		}
		
		
	}

	@Override
	public @Nullable Class<?> getObjectType() {
		System.out.println("EngineFactory.getObjectType()");
		return IEngine.class;
	}
	public boolean isSingleton() {
		System.out.println("EngineFactory.isSingleton()");
		return true;
	}
	

}
