package com.nt.boot04bulkinjection;

import com.nt.boot04bulkinjection.sbeans.PersonInfo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.JdbcTemplateAutoConfiguration;
import org.springframework.context.ConfigurableApplicationContext;

// to not get the bean of the particular bean using the autoconfiguration
@SpringBootApplication(exclude={JdbcTemplateAutoConfiguration.class})
public class Boot04BulkInjectionApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext ctx =SpringApplication.run(Boot04BulkInjectionApplication.class, args);

        PersonInfo pinfo =  ctx.getBean("pinfo",PersonInfo.class);

        System.out.println(pinfo);






        ctx.close();
    }

}
