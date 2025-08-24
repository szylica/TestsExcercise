package org.szylica.persistance.json.deserializer.generic;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.szylica.persistance.json.converter.JsonConverter;
import org.szylica.persistance.json.deserializer.JsonDeserializer;

import java.io.FileReader;
import java.lang.reflect.ParameterizedType;

@RequiredArgsConstructor
public abstract class AbstractJsonDeserializer<T> implements JsonDeserializer<T> {

    private final JsonConverter<T> converter;

    private final Class<T> type =
            (Class<T>) ((ParameterizedType)getClass().getGenericSuperclass()).getActualTypeArguments()[0];

    @SneakyThrows
    @Override
    public T fromJson(String filename) {
        try(var reader = new FileReader(filename)) {
            return converter.fromJson(reader, type);
        }
    }
}
