class FullTimeEmployee extends Employee implements Taxable, BonusEligible {

    public FullTimeEmployee(int employeeId, double salary) {
        super(employeeId, salary);
    }

    @Override
    double calculateSalary() {
        double bonus = calculateBonus();
        double tax = calculateTax();
        return salary + bonus - tax;
    }

    @Override
    public double calculateTax() {
        return salary * 0.10;
    }

    @Override
    public double calculateBonus() {
        return salary * 0.20;
    }
}