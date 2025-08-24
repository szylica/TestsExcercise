package org.szylica.persistance.serializer;

import lombok.SneakyThrows;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.szylica.persistance.PersistanceTestData;
import org.szylica.persistance.json.converter.JsonConverter;
import org.szylica.persistance.json.model.PeopleData;
import org.szylica.persistance.json.serializer.JsonSerializer;
import org.szylica.persistance.json.serializer.impl.PeopleDataJsonSerializer;

import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Paths;

import static org.szylica.persistance.PersistanceTestData.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class JsonSerializerTest {
    @Mock
    JsonConverter<PeopleData> converter;

    @InjectMocks
    PeopleDataJsonSerializer serializer;

    @Test
    void test1() {
        Mockito.doNothing()
                .when(converter)
                .toJson(
                        ArgumentMatchers.any(PeopleData.class),
                        ArgumentMatchers.any(FileWriter.class));

        serializer.toJson(PEOPLE_DATA, TEST_PEOPLE_FILENAME_2);

        Mockito.verify(converter, Mockito.times(1))
                .toJson(
                        ArgumentMatchers.any(PeopleData.class),
                        ArgumentMatchers.any(FileWriter.class));
    }

    @AfterAll
    @SneakyThrows
    static void afterALl() {
        Files.delete(Paths.get(TEST_PEOPLE_FILENAME_2));
    }

}
