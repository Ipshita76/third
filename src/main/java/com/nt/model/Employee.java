package com.nt.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data 
@AllArgsConstructor
@RequiredArgsConstructor
public class Employee {
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	private Integer eno;
	@NonNull
	private String ename;
	@NonNull
	private String desg;
	@NonNull
	private Double salary;
	private Double grossSalary;
	private Double netSalary;
}
