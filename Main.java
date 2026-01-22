public class Main {
    public static void main(String[] args) {
        PayRoll payroll = new PayRoll();

        Employee emp1 = new FullTime("Alice", 1, 5000);
        Employee emp2 = new PartTime("Bob", 2, 20, 80);

        payroll.addEmp(emp1);
        payroll.addEmp(emp2);

        payroll.display(emp1);
        payroll.display(emp2);

        payroll.removeEmp(1);
    }
}