package com.anahata.util.error;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

/**
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 */
@Slf4j
public class StackTraceParserTest {
    /**
     * Test of parse method, of class StackTraceParser.
     */
    @Test
    public void testParse() throws Exception {
        List<String> lines = new ArrayList<>(80);
        
        try (
            InputStream is = this.getClass().getResourceAsStream("/com/anahata/util/error/StackTrace.txt");
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
        ) {
            String line = br.readLine();
            
            while (line != null) {
                lines.add(line);
                line = br.readLine();
            }
        }
        
        Throwable t = StackTraceParser.parse(lines);
        t.printStackTrace();
        log.error("Error logging", t);
    }
}
