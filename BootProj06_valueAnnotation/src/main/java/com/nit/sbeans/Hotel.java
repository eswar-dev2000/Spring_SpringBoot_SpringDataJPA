package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Value;
//Hotel.java
import org.springframework.stereotype.Component;

@Component("hotel")
public class Hotel {
	@Value("12345") // direct injection
	private int hotelid;
	@Value("${hotel.name}")
	private String hotelname;
	@Value("${hotel.addrs}")
	private String hotelAddrs;
	@Value("${hotel.contactNo}")
	private long moblieNo;
	@Value("${customer.name}")
	private String custname;
	@Value("#{${menu.idlyrate} + ${menu.dosarate}+${menu.vprate}}") // SPEL for arithmetic Operation
	private double billAmount;
	@Value("${os.name}") // injected by system
	private String osName;
	@Value("${user.name}")
	private String windowsUser;
	@Value("${path}")
	private String pathData;// injected by envariable

	@Override
	public String toString() {
		return "Hotel [hotelid=" + hotelid + ", hotelname=" + hotelname + ", hotelAddrs=" + hotelAddrs + ", moblieNo="
				+ moblieNo + ", custname=" + custname + ", billAmount=" + billAmount + ", osName=" + osName
				+ ", windowsUser=" + windowsUser + ", pathData=" + pathData + "]";
	}

}
