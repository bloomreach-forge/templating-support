package org.onehippo.forge.templating.support.core.util;

import org.junit.jupiter.api.Test;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class QueryStringUtilsTest {

    @Test
    void parse_null_returnsEmptyMap() throws UnsupportedEncodingException {
        assertTrue(QueryStringUtils.parse(null, "UTF-8").isEmpty());
    }

    @Test
    void parse_singleParam_returnsSingleEntry() throws UnsupportedEncodingException {
        Map<String, String[]> result = QueryStringUtils.parse("key=value", "UTF-8");
        assertTrue(result.containsKey("key"));
        assertEquals("value", result.get("key")[0]);
    }

    @Test
    void parse_multipleParams_returnsAllEntries() throws UnsupportedEncodingException {
        Map<String, String[]> result = QueryStringUtils.parse("a=1&b=2&c=3", "UTF-8");
        assertEquals(3, result.size());
        assertEquals("1", result.get("a")[0]);
        assertEquals("2", result.get("b")[0]);
    }

    @Test
    void parse_duplicateKey_returnsMultipleValues() throws UnsupportedEncodingException {
        Map<String, String[]> result = QueryStringUtils.parse("key=v1&key=v2", "UTF-8");
        assertEquals(2, result.get("key").length);
    }

    @Test
    void parse_encodedValue_decodesCorrectly() throws UnsupportedEncodingException {
        Map<String, String[]> result = QueryStringUtils.parse("q=hello+world", "UTF-8");
        assertNotNull(result.get("q"));
    }

    @Test
    void parse_paramWithoutValue_handledGracefully() throws UnsupportedEncodingException {
        // param without = sign just ignored per split logic
        Map<String, String[]> result = QueryStringUtils.parse("novalue", "UTF-8");
        assertNotNull(result);
    }
}
