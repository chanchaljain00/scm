package smart_contact_manager.scm.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import smart_contact_manager.scm.entities.Contact;
import smart_contact_manager.scm.entities.User;
import smart_contact_manager.scm.helpers.ResourceNotFoundException;
import smart_contact_manager.scm.repositories.ContactRepository;
import smart_contact_manager.scm.services.ContactService;

@Service
public class ContactServiceImpl implements ContactService {

    @Autowired
    ContactRepository contactRepository;

    @Override
    public Contact save(Contact contact) {
       return contactRepository.save(contact);
    }

    @Override
    public Contact update(Contact contact) {
        var contactOld = contactRepository.findById(contact.getId()).orElseThrow(()->new ResourceNotFoundException("Contact not found"));
        contactOld.setAddress(contact.getAddress());
        contactOld.setDescription(contact.getDescription());
        contactOld.setEmail(contact.getEmail());
        contactOld.setFavourite(contact.getFavourite());
        contactOld.setName(contact.getName());
        contactOld.setPhone(contact.getPhone());
        contactOld.setPicture(contact.getPicture());
        return contactRepository.save(contactOld);
    }

    @Override
    public List<Contact> getAll() {
        return contactRepository.findAll();
    }

    @Override
    public Contact getById(int id) {
       return contactRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Contact not found for id: "+id));
    }

    @Override
    @Transactional
    public void delete(int id) {
        contactRepository.deleteContactNative(id);
    }


    @Override
    public List<Contact> getByUserId(int id) {
        return contactRepository.findByUserId(id);
    }

    @Override
    public Page<Contact> getByUser(User user,int page,int size,String sortBy,String direction) {
        Sort sort = direction.equals("desc")?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();

        var pageable = PageRequest.of(page, size,sort);
        return contactRepository.findByUser(user,pageable);
    }

    @Override
    public Page<Contact> searchByName(User user,String name,int page,int size,String sortBy,String direction) {
        Sort sort = direction.equals("desc")?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
        var pageable = PageRequest.of(page,size,sort);
        return  contactRepository.findByUserAndNameContaining(user,name,pageable);
    }

    @Override
    public Page<Contact> searchByEmail(User user,String email, int page, int size, String sortBy, String direction) {
        Sort sort = direction.equals("desc")?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
        var pageable = PageRequest.of(page,size,sort);
        return  contactRepository.findByUserAndEmailContaining(user,email,pageable);
    }

    @Override
    public Page<Contact> searchByPhone(User user,String phone, int page, int size, String sortBy, String direction) {
       Sort sort = direction.equals("desc")?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
       var pageable = PageRequest.of(page,size,sort);
       return  contactRepository.findByUserAndPhoneContaining(user,phone,pageable);
    }

}
