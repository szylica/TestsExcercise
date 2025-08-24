package org.szylica.persistance.json.serializer;

import com.google.gson.JsonElement;

public interface JsonSerializer<T> {
    void toJson(T data, String filename);
}
