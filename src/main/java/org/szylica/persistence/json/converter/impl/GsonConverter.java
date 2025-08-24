package org.szylica.persistance.json.converter.impl;

import com.google.gson.Gson;
import lombok.RequiredArgsConstructor;
import org.szylica.persistance.json.converter.JsonConverter;

import java.io.FileReader;
import java.io.FileWriter;

@RequiredArgsConstructor
public class GsonConverter<T> implements JsonConverter<T> {

    // nie można mockować klas które są finalne (chodzi o klasy, nie pola)
    private final Gson gson;

    @Override
    public void toJson(T data, FileWriter writer) {
        gson.toJson(data, writer);
    }

    @Override
    public T fromJson(FileReader reader, Class<T> tClass) {
        return gson.fromJson(reader, tClass);
    }
}
