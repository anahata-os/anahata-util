/*
 *  Copyright © - 2013 Crane Technical Services Pty Ltd. All rights reserved.
 */
package com.anahata.util.search.tokens;

import com.anahata.util.search.tokens.TokenType;
import com.anahata.util.search.tokens.SearchTokens;
import com.anahata.util.search.tokens.SearchToken;
import com.anahata.test.AnahataAssert;
import com.anahata.util.formatting.FormattingUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.Assert;
import static org.junit.Assert.assertNotNull;
import org.junit.Test;

/**
 * Unit tests for class SearchTokens.
 *
 * @author Robert Nagajek
 */
public class SearchTokensTest {
    /**
     * Test of createTokens method, of class SearchTokens.
     */
    @Test
    public void testCreateTokens() {
        final String query = "the rain 'in spain' falls 'mainly on the plain'";
        final List<SearchToken> expected = new ArrayList<>(15);

        expected.add(new SearchToken("the", 1, TokenType.BASIC));
        expected.add(new SearchToken("rain", 1, TokenType.BASIC));
        expected.add(new SearchToken("in spain", 4, TokenType.QUOTED));
        expected.add(new SearchToken("falls", 1, TokenType.BASIC));
        expected.add(new SearchToken("mainly on the plain", 8, TokenType.QUOTED));

        expected.add(new SearchToken(Arrays.asList(expected.get(0), expected.get(1))));
        expected.add(new SearchToken(Arrays.asList(expected.get(0), expected.get(1), expected.get(2))));
        expected.add(new SearchToken(Arrays.asList(expected.get(0), expected.get(1), expected.get(2), expected.get(3))));
        expected.add(new SearchToken(Arrays.asList(expected.get(0), expected.get(1), expected.get(2), expected.get(3),
                expected.get(4))));

        expected.add(new SearchToken(Arrays.asList(expected.get(1), expected.get(2))));
        expected.add(new SearchToken(Arrays.asList(expected.get(1), expected.get(2), expected.get(3))));
        expected.add(new SearchToken(Arrays.asList(expected.get(1), expected.get(2), expected.get(3), expected.get(4))));

        expected.add(new SearchToken(Arrays.asList(expected.get(2), expected.get(3))));
        expected.add(new SearchToken(Arrays.asList(expected.get(2), expected.get(3), expected.get(4))));

        expected.add(new SearchToken(Arrays.asList(expected.get(3), expected.get(4))));

        List<SearchToken> tokens = new SearchTokens(query).getAllTokens();
        System.out.println(FormattingUtils.collectionToTableString(tokens));
        System.out.println(FormattingUtils.collectionToTableString(expected));
        assertNotNull(tokens);
        AnahataAssert.assertCollectionEquals(expected, tokens);

        //TODO assert weight of composite tokens and token value too
    }

    /**
     * Test of createTokens method, of class SearchTokens.
     */
    @Test
    public void testCreateCompositeTokens() {
        final List<SearchToken> composition = new ArrayList<>(15);
        composition.add(new SearchToken("the", 1, TokenType.BASIC));
        composition.add(new SearchToken("rain", 1, TokenType.BASIC));

        SearchToken composite = new SearchToken(composition);
        Assert.assertEquals(composite.getType(), TokenType.COMPOSITE);
        Assert.assertEquals(composite.getWeight(), 2);
        Assert.assertEquals(composite.getToken(), "the rain");

    }
}
