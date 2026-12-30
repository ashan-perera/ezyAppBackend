package lk.jobs;




import org.junit.jupiter.api.extension.ExtendWith;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Component;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

/**
 * Unit test for simple App.
 */
@DataJpaTest
@CrossOrigin
@SpringBootTest
@ExtendWith(SpringExtension.class)
public class AppTest{

    public void testApp() {
        // SpringApplication.run(App.class, "");
        //CountryResponse CS= new CountryResponse();
        // int id= countryService.getById(1).getId();
       // assertTrue(true);


    }


}
