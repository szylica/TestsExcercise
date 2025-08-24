package org.szylica.persistance.json.deserializer;

import java.io.FileWriter;

public interface JsonDeserializer<T> {

    T fromJson(String filename);

}
