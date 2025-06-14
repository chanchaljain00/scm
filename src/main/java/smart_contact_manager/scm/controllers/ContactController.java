package smart_contact_manager.scm.controllers;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import smart_contact_manager.scm.entities.Contact;
import smart_contact_manager.scm.entities.User;
import smart_contact_manager.scm.forms.ContactForm;
import smart_contact_manager.scm.forms.ContactSearchForm;
import smart_contact_manager.scm.helpers.AppConstant;
import smart_contact_manager.scm.helpers.Helper;
import smart_contact_manager.scm.helpers.Message;
import smart_contact_manager.scm.helpers.MessageType;
import smart_contact_manager.scm.services.ContactService;
import smart_contact_manager.scm.services.ImageService;
import smart_contact_manager.scm.services.UserService;

@Controller
@RequestMapping(value = "/user/contacts")
public class ContactController {
    
    @Autowired
    ContactService contactService;
    
    @Autowired
    ImageService imageService;

    @Autowired
    UserService userService;

    Logger logger = LoggerFactory.getLogger(ContactController.class);


    @GetMapping(value = "/add")
    public String addContact(Model model){
        ContactForm contactFrom = new ContactForm();
        model.addAttribute("contactForm", contactFrom);
        return "user/add_contact";
    }

    @PostMapping(value="/add")
    public String saveContact(@Valid @ModelAttribute ContactForm contactForm,BindingResult bindingResult,Authentication authentication
    ,Model model,HttpSession session){
        System.out.println(contactForm);

        if(bindingResult.hasErrors()){
            System.out.println(bindingResult.getAllErrors());
            model.addAttribute("contactForm", contactForm);
            Message message = Message.builder().content("Please correct the following errors").type(MessageType.red)
            .build();
            session.setAttribute("message", message);
            return "user/add_contact";
        }

        String userEmail = Helper.getEmailOfLoggedInUser(authentication);
        User user = userService.getUserByEmail(userEmail);

        String pictureUrl = imageService.uploadImage(contactForm.getPicture());

        // System.out.println(user);

        Contact contact = new Contact();
        
        contact.setName(contactForm.getName());
        contact.setEmail(contactForm.getEmail());
        contact.setPhone(contactForm.getPhone());
        contact.setAddress(contactForm.getAddress());
        contact.setDescription(contactForm.getDescription());
        contact.setFavourite(contactForm.isFavourite());
        contact.setPicture(pictureUrl);
        // contact.setSocialLinks(List.of(contactForm.getLinkedin(),contactForm.getWebsite()));

        contact.setUser(user);
        contactService.save(contact);

        Message message = Message.builder().content("Contact save successfully").type(MessageType.green)
        .build();

        session.setAttribute("message", message);


        return "redirect:/user/contacts/add";
    }

    @GetMapping
    public String viewContact(@RequestParam(value = "page",defaultValue = "1") int page,
    @RequestParam(value="size",defaultValue = AppConstant.PAGE_SIZE+"") int size,
    @RequestParam(value="sortBy",defaultValue = "name") String sortBy,
    @RequestParam(value = "order",defaultValue = "desc") String direction,
        Model model,Authentication authentication){
        String userEmail = Helper.getEmailOfLoggedInUser(authentication);
        User user = userService.getUserByEmail(userEmail);

        Page<Contact> pageContact = contactService.getByUser(user,page-1,size,sortBy,direction);

        model.addAttribute("pageContact", pageContact);
        model.addAttribute("pageSize",AppConstant.PAGE_SIZE);
        model.addAttribute("contactSearchForm", new ContactSearchForm());
        
        return "user/contact";
    }


    @GetMapping(value="/search")
    public String searchHandler(@ModelAttribute ContactSearchForm contactSearchForm,
    @RequestParam(value="page",defaultValue = "1")int page,
    @RequestParam(value="size",defaultValue = AppConstant.PAGE_SIZE+"")int size,
    @RequestParam(value="sort",defaultValue = "name")String sort,
    @RequestParam(value = "order",defaultValue = "desc")String order,
    Model model,
    Authentication authentication){

        String field = contactSearchForm.getField()==null?"":contactSearchForm.getField();
        String value = contactSearchForm.getValue()==null?"":contactSearchForm.getValue();

        String email = Helper.getEmailOfLoggedInUser(authentication);
        User user = userService.getUserByEmail(email);

        Page<Contact> pageContact = null;
        if(field.equalsIgnoreCase("name")){
           pageContact = contactService.searchByName(user,value, page-1, size, sort, order);
        }else if(field.equalsIgnoreCase("email")){
           pageContact = contactService.searchByEmail(user,value, page-1, size, sort, order);
        }else if(field.equalsIgnoreCase("phone")){
           pageContact = contactService.searchByPhone(user,value, page-1, size, sort, order);
        }else{
            pageContact = contactService.getByUser(user,page-1,size,sort,order);
        }

        model.addAttribute("pageContact",pageContact);
        model.addAttribute("pageSize", AppConstant.PAGE_SIZE);
        model.addAttribute("contactSearchForm", contactSearchForm);

        return "user/contact";
    }

    @GetMapping(value="/delete/{contactId}")
    public String delete(@PathVariable("contactId")int contactId){
        contactService.delete(contactId);
        return "redirect:/user/contacts";
    }


    @GetMapping(value="edit/{contactId}")
    public String editContact(@PathVariable("contactId")int id,
    Model model){

        Contact contact = contactService.getById(id);
        ContactForm contactForm = new ContactForm();
        contactForm.setAddress(contact.getAddress());
        contactForm.setDescription(contact.getDescription());
        contactForm.setEmail(contact.getEmail());
        contactForm.setFavourite(contact.getFavourite());
        contactForm.setName(contact.getName());
        contactForm.setProfile(contact.getPicture());
        contactForm.setPhone(contact.getPhone());

        model.addAttribute("contactForm",contactForm);
        model.addAttribute("contactId", id);
        return "user/edit_contact";
    }


    @PostMapping(value = "edit/{contactId}")
    public String updateContact(@PathVariable("contactId")int id,
    @Valid @ModelAttribute("contactForm")ContactForm contactForm,
    BindingResult bindingResult,
    Model model,
    HttpSession session){

        if(bindingResult.hasErrors()){
            System.out.println(bindingResult.getAllErrors());
            Message message = Message.builder().content("Please correct the following errors").type(MessageType.red)
            .build();
            model.addAttribute("contactForm",contactForm);
            model.addAttribute("contactId", id);
            session.setAttribute("message", message);
            return "user/edit_contact";
        }

        Contact contact = contactService.getById(id);
        contact.setId(id);
        contact.setAddress(contactForm.getAddress());
        contact.setDescription(contactForm.getDescription());
        contact.setEmail(contactForm.getEmail());
        contact.setFavourite(contactForm.isFavourite());
        contact.setName(contactForm.getName());
        contact.setPhone(contactForm.getPhone());
        contact.setPicture(contactForm.getProfile());

        if(contactForm.getPicture()!=null && !contactForm.getPicture().isEmpty()){
            logger.info("image upload");
            String imageUrl = imageService.uploadImage(contactForm.getPicture());
            contact.setPicture(imageUrl);
        }

        contactService.update(contact);

        Message message = Message.builder().content("Contact updated successfully")
        .type(MessageType.green).build();

        session.setAttribute("message", message);


        return "redirect:/user/contacts/edit/"+id;
    }

}
