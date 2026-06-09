package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component("pInfo")
@PropertySource({"com/nit/commons/Info.properties","com/nit/commons/Info1.properties"})
public class PersonInfo {
	//PersonInfo
	//injecting the values to the  properities file to spring bean
	@Value("${per.id}")
	private Integer pid;
	@Value("${per.name}")
	private String pname;
	@Value("${per.add}")
	private String padd;
	@Value("${per.mobno}")
	private Long mobno;
	//injecting the direct values to spring bean properites hardcode values
	@Value("Ram")
	private String pfname;
	//injecting the system properities file
	@Value("${os.name}")
	private String os_name;
	@Value("${os.version}")
	private String os_version;
	//injecting env variable values
	@Value("${Path}")
	private String path_data;
	@Override
	public String toString() {
		return "PersonInfo [pid=" + pid + ", pname=" + pname + ", padd=" + padd + ", mobno=" + mobno + ", pfname="
				+ pfname + ", os_name=" + os_name + ", os_version=" + os_version + ", path_data=" + path_data + "]";
	}
	
	

}
