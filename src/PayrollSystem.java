public class PayrollSystem {
    public static void main(String[] args) {

        FullTimeEmployee emp1 = new FullTimeEmployee(101, 5000);
        PartTimeEmployee emp2 = new PartTimeEmployee(102, 40, 20);

        System.out.println("Full-Time Employee:");
        System.out.println("ID: " + emp1.employeeId);
        System.out.println("Final Salary: " + emp1.calculateSalary());

        System.out.println("\nPart-Time Employee:");
        System.out.println("ID: " + emp2.employeeId);
        System.out.println("Final Salary: " + emp2.calculateSalary());
    }
}