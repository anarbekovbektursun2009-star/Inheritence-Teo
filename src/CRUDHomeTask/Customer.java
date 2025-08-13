package CRUDHomeTask;

import java.time.LocalDate;
import java.util.Arrays;

public class Customer {
    private long ID;
    private String fullName;
    private int age;
    private String email;
    private LocalDate dateofBirth;
    private String phoneNumber;

    public Customer() {
    }

    public Customer(long ID, String fullName, int age, String email, LocalDate dateofBirth, String phoneNumber) {
        this.ID = ID;
        this.fullName = fullName;
        this.email = email;
        this.dateofBirth = dateofBirth;
        this.phoneNumber = phoneNumber;
    }

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDateofBirth() {
        return dateofBirth;
    }

    public void setDateofBirth(LocalDate dateofBirth) {
        this.dateofBirth = dateofBirth;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

//    DATABASE

    Customer[] customers = new Customer[10];
    int count = 0;

//    C-Create

    public void createCustomer(Customer customer) {
        customers[count++] = customer;
        System.out.println("Успешно!");
    }

    //    R-Read
    public Customer[] getAllCustomers() {
        return customers;
    }

    public Customer getByIdCustomer(long id) {
        for (Customer customer : customers) {
            if (customer.getID() == id) {
                return customer;
            }
        }
        return null;
    }

    //    U-Update
    public void updateCustomerById(long ID, Customer newCustomer) {
        for (Customer customer : customers) {
            if (customer.getID() == ID) {
                customer.setFullName(newCustomer.getFullName());
                customer.setEmail(newCustomer.getEmail());
                System.out.println("Успешно!");
                break;
            } else {
                System.out.println("Пользователь с ID :  " + ID + " не найден!");
            }
        }
    }


    // D - DELETE
    public void deleteCustomerById(long id) {
        int qeqe = -1;
        for (int i = 0; i < customers.length; i++) {
            if (customers[i].getID() == id) {
                qeqe = i;
                break;
            }
        }


        Customer[] newCustomers = new Customer[customers.length - 1];

        for (int i = 0; i < qeqe; i++) {
            newCustomers[i] = customers[i];
        }

        for (int i = 0; i < newCustomers.length; i++) {
            newCustomers[i] = customers[i + 1];
        }
        System.out.println(Arrays.toString(newCustomers));

        customers = newCustomers;
    }


    @Override
    public String toString() {
        return "\n"+"ID: " + ID +"\n"+
                "Name: " + fullName + "\n" +
                "E-mail: " + email + "\n" +
                "Date of Birth: " + dateofBirth +"\n"+
                "Phone number" + phoneNumber + "\n" +
                "Customer: " + Arrays.toString(customers) ;

    }


}

