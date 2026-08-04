package org.example;

public class Cutm_emp {

    private int empId;
    private String name;
    private String department;
    private double salary;
    private String contact;

    public Cutm_emp(int empId, String name, String department,
                    double salary, String contact) {

        this.empId = empId;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.contact = contact;
    }

    public int getEmpId()
    {
        return empId;
    }

    public String getName()
    {
        return name;
    }

    public String getDepartment()
    {
        return department;
    }

    public double getSalary()
    {
        return salary;
    }

    public String getContact()
    {
        return contact;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setDepartment(String department)
    {
        this.department = department;
    }

    public void setSalary(double salary)
    {
        this.salary = salary;
    }

    public void setContact(String contact)
    {
        this.contact = contact;
    }
}