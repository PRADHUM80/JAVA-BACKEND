package ccom.reivised.FailFast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EmployeeMain 
{
	public static void main(String[] args) 
	{
		List<Employee> emp = new ArrayList<Employee>();
		
		emp.add(new Employee(101, "Rahul", 25000.0));
		emp.add(new Employee(102, "Amit", 45000.0));
		emp.add(new Employee(103, "Priya", 35000.0));
		emp.add(new Employee(104, "Neha", 55000.0));
		emp.add(new Employee(105, "Raju", 28000.0));
		
		Iterator<Employee> itr = emp.iterator();
		
		while(itr.hasNext())
		{
			Employee employee = itr.next();
			
			if(employee.salary < 30000)
			{
				itr.remove();
			}
		}
		
		System.out.println(emp);
//		[Employee [id=102, name=Amit, salary=45000.0], Employee [id=103, name=Priya, salary=35000.0], Employee [id=104, name=Neha, salary=55000.0]]

	}
}
