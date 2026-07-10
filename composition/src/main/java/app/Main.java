package app;

public class Main {
    public static void main(String[] args) {
        Address address = new Address("123 Main St Batasan Hills", "Quezon City", "Metro Manila", "1100");
        ContactDetails contactDetails = new ContactDetails("olivercharlie@gmail.com", "555-1234");
        Student student = new Student("Oliver Charlie Lapinig", 30, address, contactDetails);
        System.out.println("Student Name: " + student.getName());
        System.out.println("Student Age: " + student.getAge());
        System.out.println("Student Address: " + student.getAddress().getStreet() + ", " + student.getAddress().getCity() + ", " + student.getAddress().getState() + " " + student.getAddress().getZipCode()); // Composition: Accessing Address through Student
        System.out.println("Student Email: " + student.getContactDetails().getEmail()); // Composition: Accessing ContactDetails through Student
        System.out.println("Student Phone: " + student.getContactDetails().getPhone()); // Composition: Accessing ContactDetails through Student
   
    }
}