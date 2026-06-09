package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component("dInfo")
public class DiagnosticCenterCatalog {
	@Value("${dc.xrayRate}")
private double xrayPrice;
	@Value("${dc.ctscanRate}")
private double ctScanPrice;
	@Value("${dc.mriscanRate}")
private double MRIScanPrice;
	@Value("${dc.ecgRate}")
private double ecgPrice;
//getter and setter methods for SPEL Operations
public void setXrayPrice(double xrayPrice) {
	this.xrayPrice=xrayPrice;
}
public double getXrayPrice() {
	return xrayPrice;
}
public double getCtScanPrice() {
	return ctScanPrice;
}
public void setCtScanPrice(double ctScanPrice) {
	this.ctScanPrice = ctScanPrice;
}
public double getMRIScanPrice() {
	return MRIScanPrice;
}
public void setMRIScanPrice(double mRIScanPrice) {
	MRIScanPrice = mRIScanPrice;
}
public double getEcgPrice() {
	return ecgPrice;
}
public void setEcgPrice(double ecgPrice) {
	this.ecgPrice = ecgPrice;
}
}
