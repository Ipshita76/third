package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.nt.dao.IEmployeeDAO;
import com.nt.model.Employee;

@Service("empService")
public class EmployeeMgmtServiceImpl implements IEmployeeMgmtService {
	@Autowired
	@Qualifier("empDAO-MySQL")
	private IEmployeeDAO empDAO;

	public EmployeeMgmtServiceImpl() {
		System.out.println("EmployeeMgmtServiceImpl.EmployeeMgmtServiceImpl()");
	}
	
	@Override
	public List<Employee> fetchEmpsByDesg(String desg1, String desg2, String desg3) throws Exception {
		
		System.out.println("EmployeeMgmtServiceImpl.fetchEmpsByDesg()");
		//convert given desgs to UPPERCASE letters(b.logic)
		desg1=desg1.toUpperCase();
		desg2=desg2.toUpperCase();
		desg3=desg3.toUpperCase();
		//use DAO
		List<Employee> list=empDAO.getEmpsByDesg(desg1,desg2,desg3);
		//calculate grossSalary and netSalary
		list.forEach(emp->{
			emp.setGrossSalary(emp.getSalary()+(emp.getSalary()*0.5));
			emp.setNetSalary(emp.getGrossSalary()-(emp.getGrossSalary()*0.2));
		});
		
		return list;
	}

	@Override
	public String registerEmployee(Employee emp) throws Exception {
		System.out.println("EmployeeMgmtServiceImpl.registerEmployee()");
	//convert desg to uppercase
		emp.setDesg(emp.getDesg().toUpperCase());
		//use DAO
		int count=empDAO.insert(emp);
		return count==0?"Employee registration failed":"Employee registration Success";
	}

}












