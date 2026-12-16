package contactservice;

/**
 * The Contact class represents a contact object with specific field constraints.
 * It ensures that all fields meet the length and null requirements upon creation,
 * and validates any subsequent updates to the updatable fields.
 */
public class Contact {
    // The unique contact ID is final so it cannot be updated after creation
    private final String contactId; 
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    /**
     * Constructor to create a new Contact.
     * Validates all input parameters against the length and null constraints.
     */
    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        // Validate contactId: cannot be null, cannot exceed 10 characters
        if (contactId == null || contactId.length() > 10) {
            throw new IllegalArgumentException("Invalid Contact ID");
        }
        // Validate firstName: cannot be null, cannot exceed 10 characters
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid First Name");
        }
        // Validate lastName: cannot be null, cannot exceed 10 characters
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid Last Name");
        }
        // Validate phone: cannot be null, must be exactly 10 digits
        if (phone == null || phone.length() != 10 || !phone.matches("\\d+")) {
            throw new IllegalArgumentException("Invalid Phone Number");
        }
        // Validate address: cannot be null, cannot exceed 30 characters
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid Address");
        }

        this.contactId = contactId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
    }

    // Accessor (Getter) Methods
    public String getContactId() { return contactId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }

    // Mutator (Setter) Methods with built-in validation for updatable fields

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid First Name");
        }
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid Last Name");
        }
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        if (phone == null || phone.length() != 10 || !phone.matches("\\d+")) {
            throw new IllegalArgumentException("Invalid Phone Number");
        }
        this.phone = phone;
    }

    public void setAddress(String address) {
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid Address");
        }
        this.address = address;
    }
}
