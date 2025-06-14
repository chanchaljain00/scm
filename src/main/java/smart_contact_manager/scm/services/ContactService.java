package smart_contact_manager.scm.services;

import java.util.List;

import org.springframework.data.domain.Page;

import smart_contact_manager.scm.entities.Contact;
import smart_contact_manager.scm.entities.User;

public interface ContactService {

    Contact save(Contact contact);
    Contact update(Contact contact);
    List<Contact> getAll();
    Contact getById(int id);
    void delete(int id);
    // List<Contact> search(String name,String email,String phone);
    List<Contact> getByUserId(int id);
    Page<Contact> getByUser(User user,int page,int size,String sortBy,String direction);

    Page<Contact> searchByName(User user,String name,int page,int size,String sortBy,String direction);
    Page<Contact> searchByEmail(User user,String email,int page,int size,String sortBy,String direction);
    Page<Contact> searchByPhone(User user,String phone,int page,int size,String sortBy,String direction);

}
