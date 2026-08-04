package org.example;
import java.util.ArrayList;
import java.util.Scanner;

public class emp_register {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Cutm_emp_DAO dao = new Cutm_emp_DAO();
        while (true) {
            System.out.println("\n--**:|| Jay Jagannath Swami ||:**--" +
                    "\n*-----Welcome to Cutm Employee Register-----*" +
                    "");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Display Employees");
            System.out.println("4. Batch Add");
            System.out.println("5. Transaction Update");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Contact Number: ");
                    String contact = sc.nextLine();
                    Cutm_emp emp = new Cutm_emp(id, name, dept, salary, contact);
                    dao.addEmployee(emp);
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    name = sc.nextLine();
                    System.out.print("Enter New Department: ");
                    dept = sc.nextLine();
                    System.out.print("Enter New Salary: ");
                    salary = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter New Contact Number: ");
                    contact = sc.nextLine();

                    Cutm_emp updateEmp = new Cutm_emp(id, name, dept, salary, contact);
                    dao.updateEmployee(updateEmp);
                    break;

                case 3:

                    dao.displayEmployees();
                    break;

                case 4:
                    System.out.print("How Many Employees Do You Want to Add? ");
                    int n = sc.nextInt();

                    ArrayList<Cutm_emp> list = new ArrayList<>();

                    for (int i = 1; i <= n; i++) {

                        System.out.println("\nEmployee " + i);

                        System.out.print("Employee ID: ");
                        id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Name: ");
                        name = sc.nextLine();
                        System.out.print("Department: ");
                        dept = sc.nextLine();
                        System.out.print("Salary: ");
                        salary = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Contact Number: ");
                        contact = sc.nextLine();
                        list.add(new Cutm_emp(id, name, dept, salary, contact));
                    }

                    dao.batchInsert(list);

                    break;

                case 5:

                    System.out.print("Enter Employee ID: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Department: ");
                    dept = sc.nextLine();
                    System.out.print("Enter New Salary: ");
                    salary = sc.nextDouble();
                    dao.transactionUpdate(id, dept, salary);
                    break;

                case 6:

                    System.out.println("Dhanyawad");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice! Please Try Again.");
            }
        }
    }
}