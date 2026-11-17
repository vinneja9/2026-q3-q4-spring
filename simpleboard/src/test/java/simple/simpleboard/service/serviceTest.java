package simple.simpleboard.service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.transaction.Transactional;
import simple.simpleboard.domain.Writing;
import simple.simpleboard.repository.WritingRepository;
@SpringBootTest
@Transactional
public class serviceTest {
    @Autowired 
    WritingRepository wr;
    @Autowired 
    WritingService ws;



    @Test 
    void testWritetext(){
        Writing write1 = new Writing();
        write1.setId(1);
        write1.setName("kim");
        write1.setTitle("hello every one");
        write1.setText("i'm kim nice to see you");
        
        ws.makeWriting(write1);
        ws.showAllWriting();

        wr.findByName("kim");
        wr.findByTitle("hello every one");
        Assertions.assertThat(write1.getName()).isEqualTo("kim");
        Assertions.assertThat(write1.getTitle()).isEqualTo("hello every one");
        Assertions.assertThat(write1.getText()).isEqualTo("i'm kim nice to see you");
        
    }
}
