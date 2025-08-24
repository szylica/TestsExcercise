package org.szylica.persistance;

import org.szylica.persistance.json.model.PeopleData;
import org.szylica.persistance.json.model.PersonData;

import java.util.ArrayList;
import java.util.List;

public interface PersistanceTestData {

    String PERSON_FILENAME = "C:\\Users\\Szymon\\Code\\KM Programs\\ProjektyLubRepo\\TestsExcercise\\data\\testPerson.json";
    String TEST_PEOPLE_FILENAME = "C:\\Users\\Szymon\\Code\\KM Programs\\ProjektyLubRepo\\TestsExcercise\\data\\testPeople.json";
    String TEST_PEOPLE_FILENAME_2 = "C:\\Users\\Szymon\\Code\\KM Programs\\ProjektyLubRepo\\TestsExcercise\\data\\testPeople2.json";
    PersonData PERSON_DATA = new PersonData(1L, "A", "AA", 20);
    PeopleData PEOPLE_DATA = new PeopleData(List.of(PERSON_DATA));

}
