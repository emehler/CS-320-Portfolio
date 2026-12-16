package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Contact class.
 * Verifies successful object creation, valid setter updates, and that
 * IllegalArgumentException is thrown whenever null, length, or format
 * constraints are violated.
 *
 * @author Eva Mehler
 * @version CS 320 Project One
 */
class ContactTest {

    /**
     * Tests that a Contact object is created successfully when all parameters
     * meet length, format, and non-null requirements.
     */
    @Test
    void testContactCreationSuccess() {
        // Create a contact using a 10-character ID (exact max length) and valid fields
        Contact contact = new Contact("1234567890", "Eva", "Mehler", "5551234567", "123 Main St");

        // Verify all fields were stored accurately
        assertEquals("1234567890", contact.getContactId());
        assertEquals("Eva", contact.getFirstName());
        assertEquals("Mehler", contact.getLastName());
        assertEquals("5551234567", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    /**
     * Tests that an IllegalArgumentException is thrown if contactId is null
     * or exceeds the 10-character limit.
     */
    @Test
    void testContactIdNullOrTooLong() {
        // Verify null contact ID is rejected
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Eva", "Mehler", "5551234567", "123 Main St");
        });

        // Verify 11-character contact ID is rejected
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "Eva", "Mehler", "5551234567", "123 Main St");
        });
    }

    /**
     * Tests that an IllegalArgumentException is thrown if firstName is null
     * or exceeds the 10-character limit.
     */
    @Test
    void testFirstNameNullOrTooLong() {
        // Verify null first name is rejected
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", null, "Mehler", "5551234567", "123 Main St");
        });

        // Verify first name longer than 10 characters is rejected
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "FirstNameTooLong", "Mehler", "5551234567", "123 Main St");
        });
    }

    /**
     * Tests that an IllegalArgumentException is thrown if lastName is null
     * or exceeds the 10-character limit.
     */
    @Test
    void testLastNameNullOrTooLong() {
        // Verify null last name is rejected
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "Eva", null, "5551234567", "123 Main St");
        });

        // Verify last name longer than 10 characters is rejected
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "Eva", "LastNameTooLong", "5551234567", "123 Main St");
        });
    }

    /**
     * Tests that an IllegalArgumentException is thrown if the phone number is null,
     * not exactly 10 digits, or contains non-numeric characters.
     */
    @Test
    void testPhoneInvalid() {
        // Verify null phone number is rejected
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "Eva", "Mehler", null, "123 Main St");
        });

        // Verify phone number with fewer than 10 digits (9 digits) is rejected
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "Eva", "Mehler", "555123456", "123 Main St");
        });

        // Verify 10-character phone number containing non-digit characters is rejected
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "Eva", "Mehler", "555123456A", "123 Main St");
        });
    }

    /**
     * Tests that an IllegalArgumentException is thrown if the address is null
     * or exceeds the 30-character limit.
     */
    @Test
    void testAddressNullOrTooLong() {
        // Verify null address is rejected
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "Eva", "Mehler", "5551234567", null);
        });

        // Verify address longer than 30 characters is rejected
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1234567890", "Eva", "Mehler", "5551234567", "123 Main St, Springfield, State, 123456");
        });
    }

    /**
     * Tests all updatable field setters (firstName, lastName, phone, address)
     * for both valid updates and invalid inputs that must throw exceptions.
     */
    @Test
    void testSettersValidAndInvalid() {
        // Create an initial valid contact
        Contact contact = new Contact("1234567890", "Eva", "Mehler", "5551234567", "123 Main St");

        // Apply valid updates to all four updatable fields
        contact.setFirstName("Jane");
        contact.setLastName("Smith");
        contact.setPhone("5559998888");
        contact.setAddress("456 Oak Ave");

        // Verify all updated values were saved properly
        assertEquals("Jane", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("5559998888", contact.getPhone());
        assertEquals("456 Oak Ave", contact.getAddress());

        // Verify invalid firstName updates throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("FirstNameTooLong"));

        // Verify invalid lastName updates throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("LastNameTooLong"));

        // Verify invalid phone updates (null, wrong length, non-digits) throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("abcdefghij"));

        // Verify invalid address updates throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress("123 Main St, Springfield, State, 123456"));
    }
}
