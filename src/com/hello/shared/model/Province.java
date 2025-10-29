package com.hello.shared.model;

import java.io.Serializable;

public class Province implements Serializable {
	private String idProvince;
	private String nameProvince;

	
	public Province() {
		
	}
	
	public Province(String idProvince, String nameProvince) {
		this.idProvince = idProvince;
		this.nameProvince = nameProvince;
	}
	public String  getIdProvince() {
		return idProvince;
	}
	public String  getNameProvince() {
		return nameProvince;
	}
}
