package com.revisied.Comparable;

public class Employee implements Comparable<Employee>
{
	int empId;
	String empName;
	
	public Employee(int empId, String empName) 
	{
		super();
		this.empId = empId;
		this.empName = empName;
	}

	@Override
	public int compareTo(Employee o) 
	{
		// TODO Auto-generated method stub
		return this.empId - o.empId;
//		return this.empName .compareTo(o.empName);
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + "]";
	}
	
	
	
}
