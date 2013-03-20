package com.anahata.util.address.au;

import com.anahata.util.lang.Nvl;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.apache.commons.lang3.text.WordUtils;

/**
 * Locality as per the Australia post.
 *
 * @author Pablo Rodriguez Pina <pablo@anahata-it.com.au>
 */
@Getter
@Setter(AccessLevel.PACKAGE)
@ToString
public class Locality {
    private String id;

    private String location;

    private String category;

    private String latitude;

    private String longitude;

    private String postcode;

    private String state;

    public String getLocation() {
        return WordUtils.capitalizeFully(Nvl.nvl(location));
    }

    public String getDisplayValue() {
        return getLocation() + " (" + state + ", " + postcode + ")";
    }
}
