package com.nt.boot04bulkinjection.sbeans;
//PersonInfo.java

import lombok.Data;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Component("pinfo")
@Data
@Setter
@ConfigurationProperties(prefix = "per.info") // bulk injection
public class PersonInfo {
    private String name;
    @Value("${per.info.addrs}") //manually adding the value for not name match property
    private String addrs1;
    private String addrs;

    private String email;
    private Long mobileno;

    //array type properties
    private String[] favColors;

    //collection type properties
    private List<String> friends;

    private Set<Long> phones;
    private Map<String,Object> idDetails;

    // has a property
    private JobDetails details;



}
