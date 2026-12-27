package net.senior.rest.api.config;

import com.fasterxml.jackson.core.*;
import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

import java.io.IOException;
import java.sql.Time;
import javax.ws.rs.ext.*;

@Provider
public class JsonConfig implements ContextResolver<ObjectMapper> {
    private final ObjectMapper mapper = new ObjectMapper()
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            .registerModule(new SimpleModule()
                    .addSerializer(Time.class, ToStringSerializer.instance)
                    .addDeserializer(Time.class, new JsonDeserializer<Time>() {
                        @Override
                        public Time deserialize(JsonParser p, DeserializationContext c) throws IOException {
                            String v = p.getText();
                            return Time.valueOf(v.length() == 5 ? v + ":00" : v);
                        }
                    }));

    @Override
    public ObjectMapper getContext(Class<?> type) {
        return mapper;
    }
}
