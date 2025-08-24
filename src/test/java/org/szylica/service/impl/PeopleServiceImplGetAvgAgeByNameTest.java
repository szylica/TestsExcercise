package org.szylica.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.szylica.service.impl.PeopleServiceImpl;

import static org.szylica.service.ServiceTestData.PEOPLE;
import static org.szylica.service.ServiceTestData.PERSON_1;

public class PeopleServiceImplGetAvgAgeByNameTest {

    private final static PeopleService peopleService = new PeopleServiceImpl(PEOPLE);


    @Test
    void test1(){
        var avg = peopleService.getAvgAgeByName("A");
        Assertions.assertEquals(10.0, avg);
    }
}
