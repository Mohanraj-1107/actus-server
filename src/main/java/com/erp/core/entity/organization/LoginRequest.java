//$Id$
package com.erp.core.entity.organization;

import org.springframework.stereotype.Component;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Component
public class LoginRequest {

	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email")
	@JsonProperty("org_email")
	private String orgEmail;

	@NotBlank(message = "Password is required")
	@Size(min = 8, max = 64, message = "Password must be between 8 and 64 characters")
	@JsonProperty("password")
	private String password;
	
	public String getOrgEmail() {
		return orgEmail;
	}
	public void setOrgEmail(String orgEmail) {
		this.orgEmail = orgEmail;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
}
