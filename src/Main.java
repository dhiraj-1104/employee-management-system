import java.util.ArrayList;
import java.util.List;

abstract class Employee{
    private String name;
    private int id;

    Employee(String name, int id){
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    abstract public double calculateSalary();


    @Override
    public String toString() {
        return "Employee[name: " +name+ " id: "+ id + " salary "+ calculateSalary()+ "]";
    }
}

class FullTimeEmployee extends Employee{
    private double monthlySalary;

    FullTimeEmployee(String name, int id, double monthlySalary){
        super(name,id);
        this.monthlySalary = monthlySalary;
    }



    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee{
    private double hrsWorked;
    private double hrsRate;

    PartTimeEmployee(String name, int id,double hrsWorked, double hrsRate){
        super(name,id);
        this.hrsWorked = hrsWorked;
        this.hrsRate = hrsRate;

    }


    @Override
    public double calculateSalary() {
        return hrsRate * hrsWorked;
    }
}

class PayrollSystem{
    private List<Employee> employeeList;

    PayrollSystem(){
        employeeList = new ArrayList<>();
    }

    public void addEmployee(Employee emp){
        employeeList.add(emp);
    }

    public void removeEmployee(int id){
        Employee employeeToRemove = null;
        for(Employee employee : employeeList){
            if(employee.getId() == id){
                employeeToRemove = employee;
                break;
            }


        }
        if(employeeToRemove != null){
            employeeList.remove(employeeToRemove);
        }
    }

    public void displayEmployee(){
        for(Employee employee: employeeList){
            System.out.println(employee);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        PayrollSystem payrollSystem = new PayrollSystem();

        FullTimeEmployee emp1 = new FullTimeEmployee("Abc",1,50000);
        PartTimeEmployee emp2 = new PartTimeEmployee("hjdf",2,20,1000);
        FullTimeEmployee emp3 = new FullTimeEmployee("Abc",3,50000);

        payrollSystem.addEmployee(emp1);
        payrollSystem.addEmployee(emp2);
        payrollSystem.displayEmployee();

        payrollSystem.removeEmployee(2);
        payrollSystem.displayEmployee();

        payrollSystem.addEmployee(emp3);

        payrollSystem.removeEmployee(1);
        payrollSystem.displayEmployee();
        System.out.println("Empty");
    }
}