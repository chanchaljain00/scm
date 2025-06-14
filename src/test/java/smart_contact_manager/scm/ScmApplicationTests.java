package smart_contact_manager.scm;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import smart_contact_manager.scm.services.EmailService;

@SpringBootTest
@Disabled
class ScmApplicationTests {

	@Test
	void contextLoads() {
	}

	@Autowired
	private EmailService emailService;

	@Test
	void sendEmailTest(){
		emailService.sendEmail("cjain0097@gmail.com", "Email Testing", "This is mail from scm projects");
	}
}
