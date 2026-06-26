package com.arrays;

//import java.util.*;

public class Employee {
	int empid;
	String empname;
	String empadd;
	int empsal;
	public Employee(int empid, String empname, String empadd, int empsal) {
		this.empid  = empid;
		this.empname = empname;
		this.empadd = empadd;
		this.empsal = empsal;
	}
	public Employee()
	{
		
	}
	
	@Override
	public String toString() {
		return "Employee [empid = " + empid + ",empname = "+ empname +", empadd= " + empadd + ", empsal=" + empsal + "]";
	}
	

}
