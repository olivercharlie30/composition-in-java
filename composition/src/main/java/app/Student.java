package app;

public class Student {

    private String name;
    private int age;
    private Address address; // Composition: Student has an Address
    private ContactDetails contactDetails; // Composition: Student has ContactDetails

    public Student(String name, int age, Address address, ContactDetails contactDetails) {
        this.name = name;
        this.age = age;
        this.address = address; // Composition: Student has an Address
        this.contactDetails = contactDetails; // Composition: Student has ContactDetails
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public Address getAddress() {
        return address;
    }
    public void setAddress(Address address) {
        this.address = address;
    }


    public ContactDetails getContactDetails() {
        return contactDetails;
    }
    public void setContactDetails(ContactDetails contactDetails) {
        this.contactDetails = contactDetails;
    }

}
