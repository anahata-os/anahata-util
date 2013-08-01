package com.anahata.util.abn;

import com.anahata.util.lang.Nvl;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.apache.commons.lang3.text.WordUtils;

/**
 *
 * @author Vijay
 */
@Data
@AllArgsConstructor
public class ABNInfo {
    private String abn;

    private boolean isABNActive;

    private String companyName;

    private boolean isCompanyActive;

    private String postCode;

    private String stateCode;

    private boolean isAddressActive;

    public String getCompanyName() {
        return WordUtils.capitalizeFully(Nvl.nvl(companyName));
    }

    public String getDisplayValue() {
        //<Company Name> (Inactive), <STATE> <POSTCODE> (Inactive),  ABN: <ABN> (Inactive)
        return getCompanyName() + (isABNActive ? "" : " (Inactive)")
                + ", " + getStateCode() + " " + getPostCode() + " " + (isAddressActive ? "" : "(Inactive)")
                + ", ABN : " + getAbn() + " " + (isABNActive ? "" : "(Inactive)") + "";
    }
}
