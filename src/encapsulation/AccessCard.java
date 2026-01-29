package encapsulation;

public class AccessCard {
	
	private double salary;
	private int emp_id;
	private String name;
	
	public void setSalary(double salary) {
		if(salary>0) {
			this.salary = salary;
		}
	}
	public double getSalary() {
		return salary;
	}
	
public class EmployeeApp{
	public static void main(String[] args) {
		AccessCard emp = new AccessCard();
		emp.emp_id = 101;
		emp.name ="shivam";
		emp.setSalary(50000);
		
		System.out.println("emp_id :"+ emp.emp_id);
		System.out.println("name :"+ emp.name);
		System.out.println("Salary : :"+ emp.getSalary());

	}

}
}
