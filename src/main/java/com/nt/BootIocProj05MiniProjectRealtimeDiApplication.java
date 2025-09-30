 package com.nt;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.controller.EmployeeOperationsController;
import com.nt.model.Employee;

@SpringBootApplication
public class BootIocProj05MiniProjectRealtimeDiApplication {

	public static void main(String[] args) {
		System.out.println("Start of main method");
		try(ConfigurableApplicationContext ctx=
				SpringApplication.run(BootIocProj05MiniProjectRealtimeDiApplication.class, args);
				Scanner sc=new Scanner(System.in)
		){
			//read the degs from enduser
			System.out.println("Enter desg 1::");
			String desg1=sc.nextLine();
			System.out.println("Enter desg 2::");
			String desg2=sc.nextLine();
			System.out.println("Enter desg 3::");
			String desg3=sc.nextLine();
			
			//get controller class object
			EmployeeOperationsController controller=
					ctx.getBean("empController",EmployeeOperationsController.class);
			//invoke the b.method
			List<Employee> list=controller.showEmployeesByDesg(desg1,desg2,desg3);
			//process the result
	
			System.out.println("Employees designation::" +desg1 + " .. " + desg2 + " .. " + desg3);
			if (list.size()!=0){
				list.forEach(emp->{
			
				System.out.println(emp);
			});
	}
		else {System.out.println("No employees found");
		}
		
		System.out.println("===================================");
		System.out.println("Enter employee name::");
		String name=sc.next();
		System.out.println("Enter employee desg::");
		String desg=sc.next();
		System.out.println("Enter employee salary::");
		Double salary=sc.nextDouble();
		
		//create model class objects having inputs
		Employee emp=new Employee(name,desg,salary);
		//invoke b method
		String msg=controller.doRegisterEmployee(emp);
		System.out.println(msg);
		
		
		
		
	}	
catch(Exception e) {
	System.out.println("Internal Problem"+e.getMessage());
	e.printStackTrace();
}
}
}
