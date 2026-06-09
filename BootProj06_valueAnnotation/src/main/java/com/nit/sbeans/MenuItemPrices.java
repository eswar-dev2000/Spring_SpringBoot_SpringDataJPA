package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Value;
//MenuItem.java
import org.springframework.stereotype.Component;

import lombok.Data;
import lombok.Getter;
@Getter
@Component("menu")
public class MenuItemPrices {
	@Value("${menu.dosarate}")
	private double dosaPrice;
	@Value("${menu.idlyrate}")
	private double idlyPrice; // injecting values by collecting from properties files
	@Value("${menu.poharate}")
	private double pohaPrice;
	@Value("${menu.vprate}")
	private double vaddapavPrice;

}
