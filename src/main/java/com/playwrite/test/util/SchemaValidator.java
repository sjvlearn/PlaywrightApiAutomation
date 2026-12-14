package com.playwrite.test.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;

import java.io.InputStream;
import java.util.Set;

public class SchemaValidator {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static void validate(String responseBody, String schemaFile) throws JsonProcessingException {
        InputStream schemaStream = SchemaValidator.class.getClassLoader().getResourceAsStream(schemaFile);
        System.out.println("Schema file :: " + schemaFile);
        if  (schemaStream == null) {
            System.out.println("Schema file not found");
        }

        JsonSchemaFactory factory =
                JsonSchemaFactory.getInstance(
                        SpecVersion.VersionFlag.V202012);

        JsonSchema schema =
                factory.getSchema(schemaStream);

        JsonNode jsonResponse =
                mapper.readTree(responseBody);

        Set<ValidationMessage> errors =
                schema.validate(jsonResponse);

        if (!errors.isEmpty()) {
            throw new AssertionError(
                    "Schema validation failed: " + errors);
        }
    }


}
