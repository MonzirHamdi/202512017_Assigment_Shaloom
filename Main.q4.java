class Employee {
    protected String name;
    protected double baseSalary;
    Employee(String name, double baseSalary) {
        this.name = name; this.baseSalary = baseSalary;
    }
    double monthlyPay() { return baseSalary; }
    void describe() {
        System.out.println(name + ": " + monthlyPay());
    }
}
class Manager extends Employee {
    private double bonus;
    Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }
    @Override
    double monthlyPay() { return super.monthlyPay() + bonus; }
}
class Intern extends Employee {
    Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }
    @Override
    double monthlyPay() { return baseSalary / 2; }
}
public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee("Ahmed", 1000);
        Manager manager = new Manager("Mohamed", 2000, 500);
        Intern intern = new Intern("Ali", 1000);
        employee.describe();
        manager.describe();
        intern.describe();
    }
}