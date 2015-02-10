/*
 * Copyright 2015 Anahata.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.anahata.util.math;

import com.anahata.util.lang.Nvl;
import java.math.BigDecimal;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.Validate;

/**
 *
 * @author Goran Lochert <goran@anahata-it.com.au>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class BigDecimalUtils {

    /**
     * Sums up all big decimals, uses BigDecimal.ZERO for null values (nvl).
     *
     * @param bds The BigDecimal instances.
     * @return Sum of all BigDecimal values.
     * @throws NullPointerException if array is null.
     */
    public static BigDecimal sum(BigDecimal... bds) {
        Validate.notNull(bds);
        
        BigDecimal ret = BigDecimal.ZERO;

        for (BigDecimal bd : bds) {
            bd = Nvl.nvl(bd);
            ret.add(bd);
        }

        return ret;
    }
}
