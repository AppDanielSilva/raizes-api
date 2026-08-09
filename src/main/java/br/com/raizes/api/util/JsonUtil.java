package br.com.raizes.api.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;

public class JsonUtil {

    private static final ObjectMapper mapper = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);

    public static <T> void salvar(String arquivo, T objeto) {
        try {
            mapper.writeValue(new File(arquivo), objeto);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static <T> T carregar(String arquivo, Class<T> classe) {
        try {
            File file = new File(arquivo);

            if (!file.exists()) {
                return null;
            }

            return mapper.readValue(file, classe);

        } catch (IOException e) {
            return null;
        }
    }
}