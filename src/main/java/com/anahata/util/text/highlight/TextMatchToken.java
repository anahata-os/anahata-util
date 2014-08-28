package com.anahata.util.text.highlight;

import lombok.*;
/**
 * Represents a token within a text with a flag indicating if the token matches a given criteria.
 *
 * TODO To be moved to AnahataUtil.
 *
 * @author pablo
 */
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@ToString
public class TextMatchToken {
    private String string;

    private boolean matching;
}
