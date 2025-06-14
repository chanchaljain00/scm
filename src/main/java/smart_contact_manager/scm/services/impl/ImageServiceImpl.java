package smart_contact_manager.scm.services.impl;

import java.io.IOException;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;

import smart_contact_manager.scm.helpers.AppConstant;
import smart_contact_manager.scm.services.ImageService;

@Service
public class ImageServiceImpl implements ImageService {

    private Cloudinary cloudinary;

    public ImageServiceImpl(Cloudinary cloudinary){
        this.cloudinary = cloudinary;
    }

    @Override
    public String uploadImage(MultipartFile image) {
        String filename = UUID.randomUUID().toString();

        try {
            byte[] data =new byte[image.getInputStream().available()];
            image.getInputStream().read(data);
            this.cloudinary.uploader().upload(data, ObjectUtils.asMap(
                "public_id",filename
            ));
            
            return this.getUrlFromPublicId(filename);
        } catch (IOException e) {
           e.printStackTrace();
           return null;
        }

    }

    @Override
    public String getUrlFromPublicId(String id) {
      return  this.cloudinary.url().transformation(new Transformation<>()
       .crop(AppConstant.CONTACT_IMAGE_CROP)
       .width(AppConstant.CONTACT_IMAGE_WIDTH)
       .height(AppConstant.CONTACT_IMAGE_HEIGHT)
       ).generate(id);
    }

}
