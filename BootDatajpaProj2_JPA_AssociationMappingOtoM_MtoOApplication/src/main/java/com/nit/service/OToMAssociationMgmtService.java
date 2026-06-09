package com.nit.service;

import java.util.List;

public interface OToMAssociationMgmtService {

	// public void saveDataUsingParent();
//	   public void saveDataUsingChild();
//	   public void loadDataUsingParent();
//	   public void loadDataUsingChild();
	// public String deleteByPersonId(int pid);

	//public void addNewChildToParentById(int pid);
	//public List<Object[]> fetchDataUsingParent();
	public List<Object[]> fetchChildToParentJoinsData();
}
