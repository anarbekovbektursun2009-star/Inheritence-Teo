package CRUDHomeTask;

import java.time.LocalDate;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer();

        Customer customer1 = new Customer();
        customer1.setID(1);
        customer1.setFullName("Anarbekov Bektursun");
        customer1.setEmail("abgmail.com");
        customer1.setDateofBirth(LocalDate.of(2009,9,5));
        customer1.setPhoneNumber("+996507953007");

        Customer customer2 = new Customer();
        customer2.setID(2);
        customer2.setFullName("ioigroigr fjirejire");
        customer2.setEmail("if@gmail.com");
        customer2.setDateofBirth(LocalDate.of(2000,2,28));
        customer2.setPhoneNumber("+996000000000");

        Customer customer3 = new Customer();
        customer3.setID(3);
        customer3.setFullName("fege fgfgrere");
        customer3.setEmail("ff@gmail.com");
        customer3.setDateofBirth(LocalDate.of(2005,12,11));
        customer3.setPhoneNumber("+99643434343");

        System.out.println();
        System.out.println();
        System.out.println();
        customer.createCustomer(customer1);
        System.out.println();
        customer.createCustomer(customer2);
        System.out.println();
        customer.createCustomer(customer3);

        System.out.println();
        System.out.println();
        System.out.println();

        System.out.println(Arrays.toString(customer.getAllCustomers()));
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println(customer.getByIdCustomer(3));

        System.out.println();
        System.out.println();
        System.out.println();
        Customer updateCustomer = new Customer();
        updateCustomer.setFullName("ktkrk vfkvfk");
        updateCustomer.setEmail("kv@gmail.com");
        customer.updateCustomerById(2,updateCustomer);

        System.out.println();
        System.out.println(Arrays.toString(customer.getAllCustomers()));

        System.out.println();
        System.out.println();
        System.out.println();
        customer.deleteCustomerById(1L);

        System.out.println();
        System.out.println(Arrays.toString(customer.getAllCustomers()));


    }
}
