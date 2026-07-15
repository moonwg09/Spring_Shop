package com.shop.service;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.shop.model.AuthorVO;

import lombok.extern.slf4j.Slf4j;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration("file:src/main/webapp/WEB-INF/spring/root-context.xml")
@Slf4j
public class AuthorServiceTests {
    
    /*AuthoreService 의존성 주입*/
    @Autowired
    private AuthorService service;
    
   @Test
   public void authorGetDetailTest() throws Exception {
	   int authorId = 20;
	   log.info("author....." + service.authorGetDetail(authorId));
   }
 
}
