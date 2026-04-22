class Employee{
	protected int empId;
	protected String empName;
	protected double basicSal;
	
	Employee(int empId,String empName,double basicSal){
		this.empId = empId;
		this.empName = empName;
		this.basicSal = basicSal;
	}
	
	double calculateSalary(){
		return basicSal;
	}
	
	void displayEmployeeDetails() {
		System.out.println("\nEmployee Details:\nEmpId: "+empId+"\nEmpName:"+empName+"\nBasicSalary:"+basicSal+"\nTotalSal:"+calculateSalary());
	}
}

class Manager extends Employee{
	private double da;
	private double hra;
	
	Manager(int empId,String empName,double basicSal,double da,double hra){
		super(empId,empName,basicSal);
		this.da=da;
		this.hra=hra;
	}
	
	@Override
	double calculateSalary() {
		return basicSal+da+hra;
	}
	
	void displayManagerDetails(){
		super.displayEmployeeDetails();
		System.out.println("\nDA:"+da+"\nHRA:"+hra);
	}
}

public class prg1 {
	public static void main(String[] args) {
		Employee emp = new Manager(101,"Rahul Sharma",40000,8000,6000);
		System.out.println("\nManager Details:\n");
		double TotalSalary = emp.calculateSalary();
		
		if(emp instanceof Manager) {
			Manager mgr = (Manager) emp;
			mgr.displayManagerDetails();
		}
		System.out.println("---------------------------");
		System.out.println("\nSalary Calculated using Runtime polymorphism: "+TotalSalary);

	}
}