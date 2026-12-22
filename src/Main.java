//import java.awt.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.concurrent.Callable;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LoginService loginService = new LoginService();
        boolean isLoggedIn = false;
        while (!isLoggedIn) {
            System.out.println("Enter your username: ");
            String username = sc.nextLine();
            System.out.println("Enter your password: ");
            String password = sc.nextLine();

            if (loginService.login(username, password)) {
                isLoggedIn = true;
                System.out.println("login succesful!");
            } else {
                System.out.println("Invalid username or password!");
            }
        }
        Menu menu = new Menu();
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
                    customerDAO = new CustomerDAO();
                    List<customer> customers = customerDAO.getallCustomer();
                    if (customers == null) {
                        System.out.println("Unable to retrieve customers. Please try again!");
                    } else if (customers.isEmpty()) {
                        System.out.println("No customers Found!");

                    } else {

                        for (customer c : customers) {
                            c.displayinfo();
                        }
                    }
                    break;

                case 3:
                    addMilkRecord(sc, milkRecordDAO, customerDAO);
                    break;

                case 4:
                    milkRecordDAO = new MilkRecordDAO();
                    List<milkrecord> milkrecords = milkRecordDAO.getAllMilkRecords();
                    if (milkrecords == null) {
                        System.out.println("Unable to retrieve milkrecords. Please try again!");
                    } else if (milkrecords.isEmpty()) {
                        System.out.println("No milkrecords Found!");

                    } else {
                        for (milkrecord m : milkrecords) {
                            m.displayinfo();
                        }
                    }

                    break;

                case 5:
                    generateBill(sc, billDAO, customerDAO, milkRecordDAO);
                    break;

                case 6:
                    billDAO = new BillDAO();
                    List<Bill> billrecords = billDAO.getAllBillRecords();
                    if (billrecords == null) {
                        System.out.println("Unable to retrieve billrecords. Please try again!");
                    } else if (billrecords.isEmpty()) {
                        System.out.println("No Billrecord Found! ");

                    } else {
                        for (Bill b : billrecords) {
                            b.displayonfo();
                        }
                    }
                    break;

                case 7:
                    System.out.println("Exit!");
                    Runnning = false;
                    break;

                default:
                    System.out.println("Invalid Choice!");


            }
        }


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
        for (milkrecord r : records) {
            b.addrecord(r);

        }

        b.calculateinfo();

        int billid = billDAO.insertBill(b);
        b.setBillid(billid);
        b.displayonfo();
        System.out.println("Generated Bill " + billid);


    }

}
