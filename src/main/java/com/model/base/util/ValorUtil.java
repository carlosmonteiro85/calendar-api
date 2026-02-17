package com.model.base.util;

import lombok.experimental.UtilityClass;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Objects;

@UtilityClass
public class ValorUtil {

    public static String formataBigdecimalEmReal(final BigDecimal valor) {
        final DecimalFormat decimalFormatReal = new DecimalFormat("R$ ###,###,##0.00", new DecimalFormatSymbols(new Locale("pt", "BR")));
        return Objects.nonNull(valor) ? decimalFormatReal.format(valor) : decimalFormatReal.format(BigDecimal.ZERO);
    }

    public static String formataBigdecimalEmDolar(final BigDecimal valor) {
        final DecimalFormat decimalFormatDolar = new DecimalFormat("USD ###,###,##0.00", new DecimalFormatSymbols(Locale.US));
        return Objects.nonNull(valor) ? decimalFormatDolar.format(valor) : decimalFormatDolar.format(BigDecimal.ZERO);
    }
}
