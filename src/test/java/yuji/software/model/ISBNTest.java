package yuji.software.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ISBNTest {
    @Test
    void shouldDeserializeFromJsonString() throws Exception {
        ISBN isbn = new ObjectMapper().readValue("\"9784087213126\"", ISBN.class);

        assertEquals("9784087213126", isbn.toString());
    }
}
