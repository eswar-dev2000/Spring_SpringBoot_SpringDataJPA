package com.nit.dao;

	import java.sql.Connection;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.sql.SQLException;
	import java.util.ArrayList;
	import java.util.List;

	import javax.sql.DataSource;

	import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.nit.model.Employee;
@Repository("oraEmpDAO")
@Profile({"uat","prod"})
public class OracleEmployeeDAOImpl implements IEmployeeDAO{
public static final String GET_EMPS_BY_DESGS="SELECT EMPNO,ENAME,JOB,SAL,DEPTNO FROM EMP WHERE JOB IN(?,?,?)" ;
	   public static final String INSERT_EMPLOYEE="INSERT INTO EMP(EMPNO,ENAME,SAL,JOB,DEPTNO) VALUES(empno_seq.nextval, ?,?,?,?)";
	   
	   @Autowired
	   private DataSource ds;
	 
		@Override
		public List<Employee> getEmployeeByDesgs(String desg1, String desg2, String desg3) throws Exception {
			List<Employee>list=new ArrayList<Employee>();
			try(Connection con=ds.getConnection();//gives pooledjdbc con object
					PreparedStatement ps=con.prepareStatement(GET_EMPS_BY_DESGS);){
			//set values to query params
			ps.setString (1,desg1);
			ps.setString(2,desg2);
			ps.setString(3,desg3);
			//executes the sql query params
			try(ResultSet rs=ps.executeQuery()){
				//copy each record of the Resultset obj to model class obj
				while(rs.next()) {
					//copy each record to Employee class obj
					Employee emp=new Employee();
					emp.setEmpno(rs.getInt(1));
					emp.setEname(rs.getString(2));
					emp.setDesg(rs.getString(3));
					emp.setSalary(rs.getDouble(4));
					emp.setDeptno(rs.getInt(5));
					
					list.add(emp);
					//add each model class object to rs
					}
			}//try2
			}//try1
			catch(SQLException se) {
				se.printStackTrace();
				throw se;//Exception rethrowing for Exception propagation
			}
			catch(Exception e) {
				e.printStackTrace();
				throw e;//Exception rethrowing for Exception propagation

			}
			
					
			return list;
		}

		//Method 
		@Override
		public int insertEmployee(Employee emp)throws Exception{
			int result=0;
			try(Connection con=ds.getConnection();
					PreparedStatement ps=con.prepareStatement(INSERT_EMPLOYEE);){
				ps.setString(1,emp.getEname());
				ps.setDouble(2,emp.getSalary());
				ps.setString(3,emp.getDesg());
				ps.setInt(4,emp.getDeptno());
			
			result =ps.executeUpdate();
		}
			catch(SQLException se) {
				se.printStackTrace();
				throw se;
			}
			catch(Exception e) {
				e.printStackTrace();
				throw e;
			}
			return result;
		}

	}//class


	
