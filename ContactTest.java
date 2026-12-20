
package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    public void testValidContact() {
        Contact contact = new Contact(
            "123", "Conner", "Smith",
            "1234567890", "789 Pine St");

        assertEquals("123", contact.getContactId());
        assertEquals("Conner", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("789 Pine St", contact.getAddress());
    }

    @Test
    public void testInvalidContactId() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "Conner", "Smith",
                "1234567890", "789 Pine St"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "Conner", "Smith",
                "1234567890", "789 Pine St"));
    }

    @Test
    public void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", null, "Smith",
                "1234567890", "789 Pine St"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "Christopher", "Smith",
                "1234567890", "789 Pine St"));
    }

    @Test
    public void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "Conner", null,
                "1234567890", "789 Pine St"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "Conner", "Longlastname",
                "1234567890", "789 Pine St"));
    }

    @Test
    public void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "Conner", "Smith",
                null, "789 Pine St"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "Conner", "Smith",
                "12345", "789 Pine St"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "Conner", "Smith",
                "abcdefghij", "789 Pine St"));
    }

    @Test
    public void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "Conner", "Smith",
                "1234567890", null));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "Conner", "Smith",
                "1234567890",
                "1234567890123456789012345678901"));
    }

    @Test
    public void testUpdateContactFields() {
        Contact contact = new Contact(
            "123", "Conner", "Smith",
            "1234567890", "789 Pine St");

        contact.setFirstName("Jessica");
        contact.setLastName("Rempe");
        contact.setPhone("9876543210");
        contact.setAddress("246 Maple Ave");

        assertEquals("Jessica", contact.getFirstName());
        assertEquals("Rempe", contact.getLastName());
        assertEquals("9876543210", contact.getPhone());
        assertEquals("246 Maple Ave", contact.getAddress());
        assertEquals("123", contact.getContactId());
    }

    @Test
    public void testInvalidUpdates() {
        Contact contact = new Contact(
            "123", "Conner", "Smith",
            "1234567890", "789 Pine St");

        assertThrows(IllegalArgumentException.class,
            () -> contact.setFirstName(null));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setLastName("Longlastname"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setPhone("123"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setAddress(null));
    }
}
