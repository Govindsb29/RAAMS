package com.restaurant.orderservice.dto;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.IOException;
import java.time.LocalTime;

public class LocalTimeDeserializer extends JsonDeserializer<LocalTime> {
    public LocalTime deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        JsonNode node = (JsonNode)p.getCodec().readTree(p);
        if (node.isTextual()) {
            String timeStr = node.asText();
            return timeStr != null && !timeStr.trim().isEmpty() ? LocalTime.parse(timeStr) : null;
        } else if (node.isObject()) {
            ObjectNode objectNode = (ObjectNode)node;
            int hour = objectNode.has("hour") ? objectNode.get("hour").asInt(0) : 0;
            int minute = objectNode.has("minute") ? objectNode.get("minute").asInt(0) : 0;
            int second = objectNode.has("second") ? objectNode.get("second").asInt(0) : 0;
            return LocalTime.of(hour, minute, second);
        } else {
            return null;
        }
    }
}
