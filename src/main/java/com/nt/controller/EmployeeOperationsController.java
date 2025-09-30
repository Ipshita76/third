package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nt.model.Employee;
import com.nt.service.IEmployeeMgmtService;

@Controller("empController")
public class EmployeeOperationsController {
	
	public EmployeeOperationsController() {
		System.out.println("EmployeeOperationsController.EmployeeOperationsController()");
	}
	@Autowired
private IEmployeeMgmtService empService;
     public List<Employee> showEmployeesByDesg(String desg1,String desg2,String desg3) throws Exception{
    	 System.out.println("EmployeeOperationsController.showEmployeesByDesg()");
     
//use service
    	 List<Employee> list=empService.fetchEmpsByDesg(desg1,desg2,desg3);
    	 return list;


}
     public String doRegisterEmployee(Employee emp)throws Exception {
    	 System.out.println("EmployeeOperationsController.doRegisterEmployee()");
    	 //use service
    	 
    	String msg=empService.registerEmployee(emp);
    	return msg;
    	 
     }
}
