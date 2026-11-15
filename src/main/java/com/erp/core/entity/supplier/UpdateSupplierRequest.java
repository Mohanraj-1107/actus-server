package com.erp.core.entity.supplier;

import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import jakarta.validation.Valid;

public class UpdateSupplierRequest {

	@Size(min = 2, max = 100, message = "Supplier name must be between 2 and 100 characters")
	private String supplierName;

	@Email(message = "Invalid email")
	private String supplierEmail;

	@Size(min = 10, max = 15, message = "Mobile number must be between 10 and 15 digits")
	private String mobileNo;

	@Size(min = 2, max = 20, message = "GST number must be between 2 and 20 characters")
	private String gstNo;

	@Size(min = 1, max = 10, message = "Address must contain between 1 and 10 entries")
	@Valid
	private List<AddressRequest> address;

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getSupplierEmail() {
		return supplierEmail;
	}

	public void setSupplierEmail(String supplierEmail) {
		this.supplierEmail = supplierEmail;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getGstNo() {
		return gstNo;
	}

	public void setGstNo(String gstNo) {
		this.gstNo = gstNo;
	}

	public List<AddressRequest> getAddress() {
		return address;
	}

	public void setAddress(List<AddressRequest> address) {
		this.address = address;
	}
}
