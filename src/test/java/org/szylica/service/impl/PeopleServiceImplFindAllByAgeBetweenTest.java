package org.szylica.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.szylica.service.impl.PeopleServiceImpl;

import java.util.List;

import static org.szylica.service.ServiceTestData.*;

public class PeopleServiceImplFindAllByAgeBetweenTest {
    private final static PeopleService peopleService = new PeopleServiceImpl(PEOPLE);

    @Test
    void test1() {
        var people = peopleService.findAllByAgeBetween(10,20);
        Assertions.assertEquals(2, people.size());
        Assertions.assertTrue(people.containsAll(List.of(PERSON_1,PERSON_2)));
    }
}
