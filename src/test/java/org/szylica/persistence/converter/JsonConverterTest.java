package org.szylica.persistance.converter;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.szylica.persistance.PersistanceTestData;
import org.szylica.persistance.extension.GsonConverterExtension;
import org.szylica.persistance.json.converter.impl.GsonConverter;
import org.szylica.persistance.json.model.PersonData;

import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Paths;

import static org.szylica.persistance.PersistanceTestData.PERSON_DATA;
import static org.szylica.persistance.PersistanceTestData.PERSON_FILENAME;

@ExtendWith(GsonConverterExtension.class)
@RequiredArgsConstructor
public class JsonConverterTest {
    private final GsonConverter<PersonData> gson;

    @Test
    @DisplayName("should does not throw exception when serialize data to json")
    void test1(){
        Assertions.assertDoesNotThrow(() -> {
           try(var writer = new FileWriter(PERSON_FILENAME)){
               gson.toJson(PERSON_DATA, writer);
           }
        });
    }

    @Test
    @SneakyThrows
    @DisplayName("should be correct person data object after deserialization")
    void test2(){
        try(var reader = new FileReader(PERSON_FILENAME)){
            var deserializedPerson = gson.fromJson(reader, PersonData.class);
            Assertions.assertEquals(PERSON_DATA, deserializedPerson);
        }
    }

    @AfterAll
    @SneakyThrows
    static void afterAll(){
        Files.delete(Paths.get(PERSON_FILENAME));
    }


}
