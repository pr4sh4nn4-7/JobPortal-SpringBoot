package com.prashanna.jobportal.user.utils;

import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber.PhoneNumber;

import org.springframework.stereotype.Component;

@Component
public class PhoneNumberValidation {

    private final PhoneNumberUtil phoneUtil = PhoneNumberUtil.getInstance();

    public boolean isValid(String phoneNumber) {
        try {
            PhoneNumber number = phoneUtil.parse(phoneNumber, null);

            return phoneUtil.isValidNumber(number);

        } catch (Exception e) {
            return false;
        }
    }

    public String format(String phoneNumber) {
        try {
            PhoneNumber number = phoneUtil.parse(phoneNumber, null);

            if (!phoneUtil.isValidNumber(number)) {
                throw new IllegalArgumentException("Invalid phone number");
            }

            return phoneUtil.format(
                    number,
                    PhoneNumberUtil.PhoneNumberFormat.E164);

        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid phone number");
        }
    }
}
