package contactservice;

import java.util.HashMap;
import java.util.Map;

/**
 * The ContactService class manages a collection of Contact objects.
 * It uses an in-memory data structure (HashMap) to store contacts by their unique ID,
 * and provides methods to add, delete, and update contacts safely.
 */
public class ContactService {
    // In-memory data structure to map unique contact IDs to their Contact objects
    private Map<String, Contact> contacts = new HashMap<>();

    /**
     * Adds a new contact to the service.
     * Throws an exception if the contact ID already exists.
     */
    public void addContact(Contact contact) {
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists.");
        }
        contacts.put(contact.getContactId(), contact);
    }

    /**
     * Deletes a contact from the service using the provided contact ID.
     * Throws an exception if the contact ID does not exist.
     */
    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID does not exist.");
        }
        contacts.remove(contactId);
    }

    /**
     * Updates an existing contact's fields.
     * Retrieves the contact by ID and updates each field individually if valid parameters are provided.
     */
    public void updateContact(String contactId, String firstName, String lastName, String phone, String address) {
        // Verify the contact exists before attempting an update
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID does not exist.");
        }
        
        Contact contact = contacts.get(contactId);
        
        // Update first name if valid
        if (firstName != null && firstName.length() <= 10) {
            contact.setFirstName(firstName);
        }
        // Update last name if valid
        if (lastName != null && lastName.length() <= 10) {
            contact.setLastName(lastName);
        }
        // Update phone if valid (exactly 10 digits)
        if (phone != null && phone.length() == 10 && phone.matches("\\d+")) {
            contact.setPhone(phone);
        }
        // Update address if valid
        if (address != null && address.length() <= 30) {
            contact.setAddress(address);
        }
    }

    /**
     * Retrieves a contact from the service by its ID.
     * Used primarily for testing to verify successful additions and updates.
     */
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }
}
