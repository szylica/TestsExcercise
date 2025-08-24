package org.szylica.persistance.json.serializer.impl;

import org.szylica.persistance.json.converter.JsonConverter;
import org.szylica.persistance.json.model.PeopleData;
import org.szylica.persistance.json.serializer.JsonSerializer;
import org.szylica.persistance.json.serializer.generic.AbstractJsonSerializer;

import java.io.FileWriter;

public class PeopleDataJsonSerializer extends AbstractJsonSerializer<PeopleData> implements JsonSerializer<PeopleData> {

    public PeopleDataJsonSerializer(JsonConverter<PeopleData> converter) {
        super(converter);
    }
}
