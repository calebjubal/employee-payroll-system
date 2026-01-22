abstract class Employee {
	private String name;
	private int id;

	public Employee(String name, int id) {
		this.id = id;
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public int getId() {
		return id;
	}
	
	public abstract double calculateSalary();

    // toString method for better representation
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Salary: " + calculateSalary();
    }
} 