package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component("pInfo")
public class PatientInfo {
	@Value("0001")
	private int pid;
	@Value("${pi.name}")
	private String pname;
	@Value("${pi.moblieno}")
	private long moblieNo;
	@Value("${pi.addrs}")
	private String addrs;
	@Value("#{${dc.xrayRate}+${dc.ctscanRate}+${dc.ecgRate}}")
	private double billamount;
	
	//setter and getters
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public long getMoblieNo() {
		return moblieNo;
	}
	public void setMoblieNo(long moblieNo) {
		this.moblieNo = moblieNo;
	}
	public String getAddrs() {
		return addrs;
	}
	public void setAddrs(String addrs) {
		this.addrs = addrs;
	}
	public double getBillamount() {
		return billamount;
	}
	public void setBillamount(double billamount) {
		this.billamount = billamount;
	}
	
	@Override
	public String toString() {
		return "PatientInfo [pid=" + pid + ", pname=" + pname + ", moblieNo=" + moblieNo + ", addrs=" + addrs
				+ ", billamount=" + billamount + " ]";
	}
	
	

}
