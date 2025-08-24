package org.szylica.persistence;

import org.szylica.persistence.json.model.PeopleData;
import org.szylica.persistence.json.model.PersonData;
import org.szylica.service.model.Person;

import java.util.List;

public interface PersistanceTestData {

    String PERSON_FILENAME = "C:\\Users\\Szymon\\Code\\KM Programs\\ProjektyLubRepo\\TestsExcercise\\data\\testPerson.json";
    String TEST_PEOPLE_FILENAME = "C:\\Users\\Szymon\\Code\\KM Programs\\ProjektyLubRepo\\TestsExcercise\\data\\testPeople.json";
    String TEST_PEOPLE_FILENAME_2 = "C:\\Users\\Szymon\\Code\\KM Programs\\ProjektyLubRepo\\TestsExcercise\\data\\testPeople2.json";
    PersonData PERSON_DATA_1 = new PersonData(1L, "A", "AA", 20);
    PersonData PERSON_DATA_2 = new PersonData(2L, "B", "BB", 30);
    PersonData PERSON_DATA_3 = new PersonData(3L, "C", "CC", 40);
    PeopleData PEOPLE_DATA = new PeopleData(List.of(PERSON_DATA_1));

    List<Person> PEOPLE = List.of(
            Person.from(PERSON_DATA_1),
            Person.from(PERSON_DATA_2),
            Person.from(PERSON_DATA_3)
    );

}
