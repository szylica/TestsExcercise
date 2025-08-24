package org.szylica.service.model;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.szylica.persistence.json.model.PersonData;

@RequiredArgsConstructor
@EqualsAndHashCode
@ToString
@Builder
public class Person {
    private final Long id;
    private final String name;
    private final String surname;
    private final int age;

    public int getAge() {
        return age;
    }

    public boolean hasAgeBetween(int ageFrom, int ageTo) {
        return ageFrom <= age && age <= ageTo;
    }

    public boolean hasName(String name) {
        return this.name.equalsIgnoreCase(name);
    }

    public static Person from(PersonData personData) {
        return Person
                .builder()
                .id(personData.id())
                .name(personData.name())
                .surname(personData.surname())
                .age(personData.age())
                .build();
    }
}