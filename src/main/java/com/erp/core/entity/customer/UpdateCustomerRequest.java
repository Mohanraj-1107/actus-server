package com.erp.core.entity.customer;

import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import jakarta.validation.Valid;

public class UpdateCustomerRequest {

	@Size(min = 2, max = 100, message = "Customer name must be between 2 and 100 characters")
	private String customerName;

	@Email(message = "Invalid email")
	private String customerEmail;

	@Size(min = 10, max = 15, message = "Mobile number must be between 10 and 15 digits")
	private String mobileNo;

	@Size(min = 2, max = 20, message = "GST number must be between 2 and 20 characters")
	private String gstNo;

	@Size(min = 1, max = 10, message = "Address must contain between 1 and 10 entries")
	@Valid
	private List<AddressRequest> address;

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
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
