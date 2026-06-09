package com.nit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.nit.BootDatajpaproj1CrudRepoistarySaveAll;
import com.nit.Entity.Employee;
import com.nit.Service.EmployeeService;

@Component
public class Runner implements CommandLineRunner {

    private final BootDatajpaproj1CrudRepoistarySaveAll bootDatajpaproj1CrudRepoistarySaveAll;
	@Autowired
	private EmployeeService empSer;

    Runner(BootDatajpaproj1CrudRepoistarySaveAll bootDatajpaproj1CrudRepoistarySaveAll) {
        this.bootDatajpaproj1CrudRepoistarySaveAll = bootDatajpaproj1CrudRepoistarySaveAll;
    }

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		Employee emp1 = new Employee("ESWAR", 50000.00);
		Employee emp2 = new Employee("RAMANA", 60000.00);
		Employee emp3 = new Employee("Paramesh", 80000.00);
		List<Employee> emp = List.of(emp1, emp2, emp3);
		/*try {
			empSer.saveAllEmployees(emp);

		} catch (Exception e) {
			e.printStackTrace();
		}*/
//		try {
//			Employee e = empSer.getEmployeeById(38);
//			System.out.println(e);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		/*
		 * try { List<Employee> e=empSer.getAllEmployees();
		 * e.forEach(System.out::println);
		 * 
		 * 
		 * }catch(Exception e) { e.printStackTrace(); }
		 */
		/*
		 * try { long co=empSer.getEmployeeCount();
		 * System.out.println("Total Employee Count:-" +co);
		 * 
		 * }catch(Exception e) { e.printStackTrace(); }
		 */
		/*
		 * try { empSer.deleteByEmploeeId(14);
		 * System.out.println("The record is successfully deleted"); } catch (Exception
		 * e) { e.printStackTrace(); }
		 */
		/*
		 * try { String msg = empSer.deleteAllEmployee(); System.out.println(msg); }
		 * catch (Exception e) { e.printStackTrace(); }
		 */
		try {
			boolean status=empSer.checkEmployeeExists(38);
			if(status) {
				System.out.println("Employee Exists");
				
			}else {
				System.out.println("Employee not Found");
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
