package com.nt.boot04bulkinjection;

import com.nt.boot04bulkinjection.sbeans.PersonInfo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Boot04BulkInjectionApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext ctx =SpringApplication.run(Boot04BulkInjectionApplication.class, args);

        PersonInfo pinfo =  ctx.getBean("pinfo",PersonInfo.class);

        System.out.println(pinfo);


        ctx.close();
    }

}
