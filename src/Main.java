//import java.awt.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        Scanner sc = new Scanner(System.in);
        CustomerDAO customerDAO = new CustomerDAO();
        MilkRecordDAO milkRecordDAO = new MilkRecordDAO();
        BillDAO billDAO = new BillDAO();

        boolean Runnning = true;
        while (Runnning) {
            menu.displayMenu();
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a Number!");
                continue;
            }


            switch (choice) {

                case 1:
                    addCustomer(sc, customerDAO);
                    break;

                case 2:
                    System.out.println("View All Customers");
                    break;

                case 3:
                    addMilkRecord(sc, milkRecordDAO, customerDAO);
                    break;

                case 4:
                    System.out.println("View All Milk Record");
                    break;

                case 5:
                    generateBill(sc, billDAO, customerDAO, milkRecordDAO);
                    break;

                case 6:
                    System.out.println("View Bills");
                    break;

                case 7:
                    System.out.println("Exit!");
                    Runnning = false;
                    break;

                default:
                    System.out.println("Invalid Choice!");


            }
        }


//
//        String billdate = LocalDate.now().toString();
//
//        Bill b = new Bill(1, CustomerId, milkrate, amountpaid, billdate);
//        if (m1 != null) {
//            b.addrecord(m1);
//        }
//        b.calculateinfo();
//        b.displayonfo();
//
//        BillDAO billDAO = new BillDAO();
//        int billid = billDAO.insertBill(b);
//        System.out.println("Generated Bill " + billid);
    }

    public static void addCustomer(Scanner sc, CustomerDAO customerDAO) {
        String name;
        while (true) {
            System.out.println("ENTER NAME: ");
            name = sc.nextLine();

            if (name.trim().isEmpty()) {
                System.out.println("Name Cannot Be Empty!");
                continue;
            }
            break;


        }
        String address;
        while (true) {
            System.out.println("ENTER ADDRESS: ");
            address = sc.nextLine();

            if (address.trim().isEmpty()) {
                System.out.println("Address Cannot Be Empty!");
                continue;
            }
            break;
        }
        String number;

        while (true) {
            System.out.println("ENTER NUMBER: ");
            number = sc.nextLine().trim();

            if (number.isEmpty()) {
                System.out.println("Number Cannot Be Empty!");
                continue;
            }
            if (!number.matches("[1-9][0-9]{9}")) {
                System.out.println("Enter a valid 10-Digit number!");
                continue;
            }
            break;
        }

        int CustomerId = customerDAO.insertCustomer(name, number, address);
        System.out.println("Generated Id :" + CustomerId);
        customer customer = customerDAO.getCustomerbyId(CustomerId);
        System.out.println(customer.getname());
    }

    public static void addMilkRecord(Scanner sc, MilkRecordDAO milkRecordDAO, CustomerDAO customerDAO) {


        System.out.println("Enter Customer ID: ");
        int customerId = Integer.parseInt(sc.nextLine());

        customer customer = customerDAO.getCustomerbyId(customerId);
        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        System.out.println("MORNING MILK: ");
        double morningquantity = sc.nextDouble();

        System.out.println("EVENING MILK: ");
        double eveningquantity = sc.nextDouble();
        sc.nextLine();

        String date = LocalDate.now().toString();


        milkrecord m1 = null;
        while (m1 == null) {
            try {
                m1 = new milkrecord(customerId, morningquantity, eveningquantity, date);


            } catch (InvalidMilkQuantityException e) {
                System.out.println(e.getMessage());

                System.out.println("Enter Morning Quantity Again");
                morningquantity = sc.nextDouble();

                System.out.println("Enter Evening Quantity Again");
                eveningquantity = sc.nextDouble();

            }
        }

        milkRecordDAO.insertMilkRecord(customerId, morningquantity, eveningquantity, date);


        m1.calculateinfo();
        m1.displayinfo();
    }

    public static void generateBill(Scanner sc, BillDAO billDAO, CustomerDAO customerDAO, MilkRecordDAO milkRecordDAO) {
        System.out.println("Enter Customer ID: ");
        int customerId = Integer.parseInt(sc.nextLine());

        customer customer = customerDAO.getCustomerbyId(customerId);
        if (customer == null) {
            System.out.println("Customer not found! ");
            return;
        }

        System.out.println("Enter Month(1-12): ");
        int month = Integer.parseInt(sc.nextLine());

        System.out.println("Enter Year(e.g. 2026: ");
        int year = Integer.parseInt(sc.nextLine());

        List<milkrecord> records = milkRecordDAO.getMilkRecordByCustomerId(customerId, month, year);


        if (records.isEmpty()) {
            System.out.println("MilkRecord Not Found! ");
            return;
        }

        double milkrate = 0;
        while (true) {


            try {
                System.out.println("Milk Rate: ");
                milkrate = sc.nextDouble();
                if (milkrate <= 0) {
                    System.out.println("Invalid Milk Rate!");
                    continue;
                }
                break;

            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Invalid Input!");
            }
        }


        double amountpaid = 0;
        while (true) {
            try {
                System.out.println("Amount Paid: ");
                amountpaid = sc.nextDouble();
                sc.nextLine();
                if (amountpaid < 0) {
                    System.out.println("Invalid Amount!");
                    continue;
                }
                break;
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Invalid Input!");
            }
        }


        String billdate = LocalDate.now().toString();

        Bill b = new Bill(0, customerId, milkrate, amountpaid, billdate);
        for(milkrecord r : records){
            b.addrecord(r);

        }

        b.calculateinfo();
        b.displayonfo();


        int billid = billDAO.insertBill(b);
        System.out.println("Generated Bill " + billid);


    }
}