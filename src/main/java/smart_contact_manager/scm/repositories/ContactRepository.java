package smart_contact_manager.scm.repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import smart_contact_manager.scm.entities.Contact;
import smart_contact_manager.scm.entities.User;

@Repository
public interface ContactRepository extends JpaRepository<Contact,Integer> {
    Page<Contact> findByUser(User user,Pageable pageable);

    @Query("Select c from Contact c where c.user.id= :userId")
    List<Contact> findByUserId(@Param("userId") int userId);    

    Page<Contact> findByUserAndNameContaining(User user,String name,Pageable pageable);
    Page<Contact> findByUserAndEmailContaining(User user,String email,Pageable pageable);
    Page<Contact> findByUserAndPhoneContaining(User user,String phone,Pageable pageable);

    @Modifying
    @Query(value = "DELETE FROM contacts WHERE id = :id", nativeQuery = true)
    void deleteContactNative(@Param("id") int id);

}
