package org.szylica.persistance.json.deserializer.impl;

import org.szylica.persistance.json.converter.JsonConverter;
import org.szylica.persistance.json.deserializer.JsonDeserializer;
import org.szylica.persistance.json.deserializer.generic.AbstractJsonDeserializer;
import org.szylica.persistance.json.model.PeopleData;

public class PeopleDataJsonDeserializer extends AbstractJsonDeserializer<PeopleData> implements JsonDeserializer<PeopleData> {
    public PeopleDataJsonDeserializer(JsonConverter<PeopleData> converter) {
        super(converter);
    }
}
