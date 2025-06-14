package smart_contact_manager.scm.services;

import org.springframework.web.multipart.MultipartFile;

public interface ImageService {

    String uploadImage(MultipartFile image);

    String getUrlFromPublicId(String id);

}
