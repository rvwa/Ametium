package com.ametium;

import com.google.gson.JsonObject;

public record LoadConfigChange(String f, JsonObject a) implements ConfigChange {

}
