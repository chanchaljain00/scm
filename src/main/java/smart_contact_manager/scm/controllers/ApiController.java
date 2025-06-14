package smart_contact_manager.scm.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import smart_contact_manager.scm.entities.Contact;
import smart_contact_manager.scm.services.ContactService;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    ContactService contactService;

    @GetMapping("/contact/{contactId}")
    public Contact getContact(@PathVariable int contactId){
        return contactService.getById(contactId);
    }

}
