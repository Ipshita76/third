package com.nt.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.nt.model.Employee;

@Repository("empDAO-MySQL")
public class EmployeeDAOImpl implements IEmployeeDAO {

	
	
	private static final String GET_EMP_BY_DESG = "SELECT ENO, ENAME, DESG, SALARY FROM EMPLOYEE WHERE DESG IN (?,?,?) ORDER BY DESG";
	private static final String INSERT_EMP_QUERY = "INSERT INTO EMPLOYEE(ENAME ,DESG ,SALARY) VALUES(?,?,?)"; 
	//Instead of giving ENO as input(in ?) we give it SEQUENCE generated value
	@Autowired
   private DataSource ds;
	public EmployeeDAOImpl() {
		System.out.println("EmployeeDAOImpl.EmployeeDAOImpl()");
	}
	
	@Override
	public List<Employee> getEmpsByDesg(String desg1, String desg2, String desg3) throws Exception {
	 System.out.println("EmployeeDAOImpl.getEmpsByDesg()"+ds.getClass());
	 List<Employee> list=null;

	 
	 try(	//get pooled JDBC connection
			 Connection con=ds.getConnection();
			 //execute same query for multuple time;create PreparedStatement object
			 PreparedStatement ps=con.prepareStatement(GET_EMP_BY_DESG);
			 
			 ){
		//set the values to query params
		 ps.setString(1, desg1);
		 ps.setString(2, desg2);
		 ps.setString(3, desg3);
		 //execute the SELECT query and get ResultSet object
		 try(ResultSet rs=ps.executeQuery()){
			 //copy the records of ResultSet obj to List collection as JavaBean class object
			 list=new ArrayList<Employee>();
			 while(rs.next()) {
				 //copy each record to JB class obj
				 Employee emp=new Employee();
				 emp.setEno(rs.getInt(1));
				 emp.setEname(rs.getString(2));
				 emp.setDesg(rs.getString(3));
				 emp.setSalary(rs.getDouble(4));
				 //add each JB class obj(model class) to List collection
				 list.add(emp);
				 
			 }//while closed
				
		 }//try2 closed
	 }//try1 closed
	
	catch(SQLException se) {//for handling known exception
		throw se;//exception rethrowing for propogation
	}
	 catch(Exception e) {
		 throw e;//exception rethrowing for propogation
	 }
	 return list;
	 }//end of the method

	@Override
	public int insert(Employee emp) throws Exception {
		
		 try(	//get pooled JDBC connection
				 Connection con=ds.getConnection();
				 //execute same query for multuple time;create PreparedStatement object
				 PreparedStatement ps=con.prepareStatement(INSERT_EMP_QUERY)){
			//set the values to query params
			 ps.setString(1,emp.getEname() );//taking 1,2,3 bcz ? order is 1,2,3....we wont see seq generated value is taking which position
			 ps.setString(2,emp.getDesg());
			 ps.setDouble(3, emp.getSalary());
			//execute the NON-SELECT query
			 int count=ps.executeUpdate();
		return count;
	}
		 catch(SQLException se) {
			 throw se;
		 }
		 catch(Exception e) {
			 throw e;
		 }
	}
	}//end of the class

	

	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
