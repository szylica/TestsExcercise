package org.szylica.persistance.deserializer;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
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
import org.szylica.persistance.json.deserializer.impl.PeopleDataJsonDeserializer;
import org.szylica.persistance.json.model.PeopleData;

import java.io.FileReader;

import static org.szylica.persistance.PersistanceTestData.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class JsonDeserializerTest {

    @Mock
    private JsonConverter<PeopleData> jsonConverter;

    @InjectMocks
    private PeopleDataJsonDeserializer peopleDataJsonDeserializer;

    @Test
    @DisplayName("")
    void test1() {
        Mockito.when(jsonConverter.fromJson(
                ArgumentMatchers.any(FileReader.class),
                ArgumentMatchers.any(PeopleData.class.getClass())))
                .thenReturn(PEOPLE_DATA);

        Assertions.assertEquals(
                PEOPLE_DATA,
                peopleDataJsonDeserializer.fromJson(TEST_PEOPLE_FILENAME)
        );
    }

}
