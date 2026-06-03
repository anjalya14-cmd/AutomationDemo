package oops;

public class Employee {

		String empname;
		int empid;
		int empsalary;
		String empdesignation;
		public void display()
		{
			System.out.println(empname);
			System.out.println(empid);
			System.out.println(empsalary);
			System.out.println(empdesignation);
		}
		
		
public static void main(String[] args) {
			
			Employee emp=new Employee();
			emp.empname="anu";
			emp.empid=100;
			emp.empsalary=70000;
			emp.empdesignation="Tester";
			emp.display();
			

	}

}
