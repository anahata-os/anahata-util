package com.anahata.util.search;

import com.anahata.util.lang.AnahataStringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;

/**
 * Convenience methods to work with strings involved in search queries.
 *
 * @author pablo
 */
@NoArgsConstructor(access = AccessLevel.NONE)
public final class SearchUtils {
    /**
     * Splits a string into tokens divided by a whitespace but ignoring white spaces in quote or double quote delimited
     * sections. For example <hi>one 'two three'</hi> would return 2 tokens: 'one' and 'two three'
     *
     * @param queryString the string to split into tokens.
     * @return the list of tokens.
     */
    public static List<String> tokenize(String queryString) {
        List<String> matchList = new ArrayList<>();
        Pattern regex = Pattern.compile("[^\\s\"']+|\"([^\"]*)\"|'([^']*)'");
        Matcher regexMatcher = regex.matcher(queryString);
        while (regexMatcher.find()) {
            if (regexMatcher.group(1) != null) {
                // Add double-quoted string without the quotes
                matchList.add(regexMatcher.group(1));
            } else if (regexMatcher.group(2) != null) {
                // Add single-quoted string without the quotes
                matchList.add(regexMatcher.group(2));
            } else {
                // Add unquoted word
                matchList.add(regexMatcher.group());
            }
        }
        return matchList;
    }

    /**
     * Performs a case-insensitive check on whether <tt>source</tt> contains any of the strings in <tt>tokens</tt>.
     *
     * @param source the source string
     * @param tokens the tokens we are checking for
     * @return true if source contains any of tokens
     */
    public static boolean contains(Object source, String[] tokens) {
        if (source == null || tokens == null || tokens.length == 0) {
            return false;
        }

        String sourceString = String.valueOf(source);
        for (String token : tokens) {
            Validate.notNull(token, "Tokens contains null element");
            Pattern pattern = makeTokenMatchPattern(token.toLowerCase());
            Matcher m = pattern.matcher(sourceString);
            if (m.find()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Makes a regular expression pattern for a given string which will match strings containing
     * <code>plain<code> even
     * if the string contains white spaces or characters surrounded by round bracketsL '(', ')'.
     *
     * @param token
     * @return the pattern
     */
    public static Pattern makeTokenMatchPattern(String token) {

        StringBuilder sb = new StringBuilder();
        char[] carray = token.toCharArray();
        for (int i = 0; i < carray.length; i++) {
            sb.append("\\s*?");
            sb.append(Pattern.quote(")")).append("*?");
            sb.append("\\s*?");
            sb.append(Pattern.quote("(")).append("*?");

            //#CTS-84 escape other character as user can enter special characters such as $ or *
            sb.append(Pattern.quote(String.valueOf(carray[i])));
        }

        sb.append("\\s*?");
        sb.append(Pattern.quote(")")).append("*?");
        sb.append("\\s*?");
        sb.append(Pattern.quote("(")).append("*?");


        Pattern pattern = Pattern.compile(sb.toString(), Pattern.CASE_INSENSITIVE);
        return pattern;
    }

    /**
     * Converts a full list of objects into a sublist containing the 'page' (in pagination terms) specified by the
     * search request.
     *
     * @param <T> the type of the list elements
     * @param request the search request.
     * @param fullList the full list
     * @return the sublist.
     */
    public static <T> List<T> makePage(SearchRequest request, List<T> fullList) {
        int fromIdx = Math.min(request.getStartIndex(), fullList.size());

        int toIdx = Math.min(request.getStartIndex() + request.getPageSize(), fullList.size());

        return fullList.subList(fromIdx, toIdx);
    }
}
