package com.prashanna.jobportal.user.utils;

import java.util.Locale;

public class InputNormalization {
    /* email */
    public static String nomalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);

    }

    public static String normalizeName(String fullName) {
        return fullName.trim().toLowerCase(Locale.ROOT);

    }

}
