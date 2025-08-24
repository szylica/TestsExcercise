package org.szylica.persistance.json.serializer.generic;

import com.google.gson.Gson;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.szylica.persistance.json.converter.JsonConverter;
import org.szylica.persistance.json.serializer.JsonSerializer;

import java.io.FileWriter;

@RequiredArgsConstructor
public class AbstractJsonSerializer<T> implements JsonSerializer<T> {

    private final JsonConverter<T> converter;

    @SneakyThrows
    @Override
    public void toJson(T data, String filename) {
        try(var writer = new FileWriter(filename)){
            converter.toJson(data, writer);
        }
    }
}
