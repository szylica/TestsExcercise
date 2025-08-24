package org.szylica.service.impl;

import lombok.RequiredArgsConstructor;
import org.szylica.service.PeopleService;
import org.szylica.service.model.Person;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class PeopleServiceJsonImpl implements PeopleService {

    private final List<Person> people;

    @Override
    public List<Person> findAllByAgeBetween(int ageFrom, int ageTo) {
        if (ageFrom > ageTo) {
            throw new IllegalArgumentException("The age range is not correct");
        }
        return people
                .stream()
                .filter(person -> person.hasAgeBetween(ageFrom, ageTo))
                .toList();
    }

    @Override
    public double getAvgAgeByName(String name) {
        return people
                .stream()
                .filter(person -> person.hasName(name))
                .collect(Collectors.summarizingDouble(Person::getAge))
                .getAverage();
    }
}
