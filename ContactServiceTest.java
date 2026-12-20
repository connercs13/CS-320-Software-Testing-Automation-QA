
package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    @Test
    public void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("123", "Conner", "Smith",
                "1234567890", "789 Pine St");

        service.addContact(contact);

        assertSame(contact, service.getContact("123"));
    }

    @Test
    public void testDuplicateContactId() {
        ContactService service = new ContactService();

        service.addContact(new Contact("123", "Conner", "Smith",
                "1234567890", "789 Pine St"));

        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(new Contact("123", "Jessica", "Rempe",
                    "9876543210", "246 Maple Ave")));
    }

    @Test
    public void testDeleteContact() {
        ContactService service = new ContactService();

        service.addContact(new Contact("123", "Conner", "Smith",
                "1234567890", "789 Pine St"));

        service.deleteContact("123");

        assertNull(service.getContact("123"));
    }

    @Test
    public void testDeleteMissingContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class,
                () -> service.deleteContact("999"));
    }

    @Test
    public void testUpdateContact() {
        ContactService service = new ContactService();

        service.addContact(new Contact("123", "Conner", "Smith",
                "1234567890", "789 Pine St"));

        service.updateContact("123", "Jessica", "Rempe",
                "9876543210", "246 Maple Ave");

        Contact updated = service.getContact("123");

        assertEquals("123", updated.getContactId());
        assertEquals("Jessica", updated.getFirstName());
        assertEquals("Rempe", updated.getLastName());
        assertEquals("9876543210", updated.getPhone());
        assertEquals("246 Maple Ave", updated.getAddress());
    }

    @Test
    public void testUpdateMissingContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () ->
            service.updateContact("999", "Jessica", "Rempe",
                    "9876543210", "246 Maple Ave"));
    }

    @Test
    public void testUpdateInvalidContact() {
        ContactService service = new ContactService();

        service.addContact(new Contact("123", "Conner", "Smith",
                "1234567890", "789 Pine St"));

        assertThrows(IllegalArgumentException.class, () ->
            service.updateContact("123", "Jessica", "Rempe",
                    "123", "246 Maple Ave"));

        assertEquals("Conner",
                service.getContact("123").getFirstName());
    }
}
