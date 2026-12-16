package model;

public class User {

    private int id;
    private String name;
    private String email;
    private String address;
    private String postcode;
    private double salary;

    public User(int id, String name, String address,
                String email, String postcode, double salary) {

        this.id = id;
        this.name = name;
        this.address = address;
        this.email = email;
        this.postcode = postcode;
        this.salary = salary;
    }
    @Override
    public String toString() {
        return "Customer ID: " + id +
                "\nCustomer Name: " + name +
                "\nEmail: " + email +
                "\nAddress: " + address +
                "\nPostcode: " + postcode +
                "\nSalary: " + salary;
    }

}
