package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the ContactService class.
 * Verifies adding unique contacts, rejecting duplicate IDs, deleting contacts,
 * updating contact fields, and handling non-existent contact IDs.
 *
 * @author Eva Mehler
 * @version CS 320 Project One
 */
class ContactServiceTest {
    private ContactService service;

    /**
     * Initializes a fresh instance of ContactService before each test
     * to guarantee test isolation.
     */
    @BeforeEach
    void setUp() {
        service = new ContactService();
    }

    /**
     * Tests that a valid contact is successfully added to the service's memory structure.
     */
    @Test
    void testAddContactSuccess() {
        Contact contact = new Contact("1", "Eva", "Mehler", "5551234567", "123 Main St");
        service.addContact(contact);

        // Confirm the stored contact matches the object that was added
        assertEquals(contact, service.getContact("1"));
    }

    /**
     * Tests that the service rejects adding a new contact if the ID already exists.
     */
    @Test
    void testAddDuplicateContactId() {
        Contact contact1 = new Contact("1", "Eva", "Mehler", "5551234567", "123 Main St");
        Contact contact2 = new Contact("1", "John", "Doe", "5559876543", "456 Oak St");

        // Add the first contact with ID "1"
        service.addContact(contact1);

        // Attempting to add a second contact with the same ID "1" must throw an exception
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact2);
        });
    }

    /**
     * Tests that an existing contact can be successfully removed by its ID.
     */
    @Test
    void testDeleteContactSuccess() {
        Contact contact = new Contact("1", "Eva", "Mehler", "5551234567", "123 Main St");
        service.addContact(contact);

        // Remove the contact and verify it can no longer be retrieved
        service.deleteContact("1");
        assertNull(service.getContact("1"));
    }

    /**
     * Tests that attempting to delete a contact ID that does not exist
     * throws an IllegalArgumentException.
     */
    @Test
    void testDeleteNonExistentContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("999");
        });
    }

    /**
     * Tests that existing contact fields can be updated successfully using a valid ID.
     */
    @Test
    void testUpdateContactSuccess() {
        Contact contact = new Contact("1", "Eva", "Mehler", "5551234567", "123 Main St");
        service.addContact(contact);

        // Update all four updatable fields for contact ID "1"
        service.updateContact("1", "Jane", "Smith", "5559998888", "789 Pine St");

        // Retrieve the contact and verify every field reflects the new values
        Contact updatedContact = service.getContact("1");
        assertEquals("Jane", updatedContact.getFirstName());
        assertEquals("Smith", updatedContact.getLastName());
        assertEquals("5559998888", updatedContact.getPhone());
        assertEquals("789 Pine St", updatedContact.getAddress());
    }

    /**
     * Tests that attempting to update a contact ID that does not exist
     * throws an IllegalArgumentException.
     */
    @Test
    void testUpdateNonExistentContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateContact("999", "Jane", "Smith", "5559998888", "789 Pine St");
        });
    }
}
