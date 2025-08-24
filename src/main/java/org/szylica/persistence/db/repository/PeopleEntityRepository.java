package org.szylica.persistance.db.repository;

import org.szylica.persistance.db.model.PersonEntity;
import org.szylica.service.model.Person;

import java.util.List;

public interface PeopleEntityRepository extends CrudRepository<PersonEntity> {

    List<PersonEntity> findAllByAgeBetween(int ageFrom, int ageTo);
    List<PersonEntity> findAllByName(String name);

}
