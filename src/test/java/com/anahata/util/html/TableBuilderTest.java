package com.anahata.util.html;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

/**
 *
 * @author Robert Nagajek
 */
public class TableBuilderTest {
    /**
     * Test of build method, of class TableBuilder.
     */
    @Test
    public void testBuild() {
        String table = new TableBuilder()
                .style("font-size: 12px;")
                .th("First Column")
                .th("color: red;", "Second Column")
                .tr()
                    .td("width: 120px;", "Row 1 Col 1")
                    .td("Row 1 Col 2")
                .tr()
                    .td("Row 2 Col 1")
                    .td("Row 2 Col 2")
                .tr()
                    .td(null, "Row 3 Col1-2", 2)
                .build();
        final String expected = "<table style='font-size: 12px;'><thead><tr><th>First Column</th><th style='color: red;'>Second Column</th></tr></thead><tbody><tr><td style='width: 120px;'>Row 1 Col 1</td><td>Row 1 Col 2</td></tr><tr><td>Row 2 Col 1</td><td>Row 2 Col 2</td></tr><tr><td colspan='2'>Row 3 Col1-2</td></tr></tbody></table>";
        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + table);
        assertEquals(expected, table);
    }
}
