package com.interview.qa.api;

public record ExpectedUserInfo(
        String name,
        String surname,
        String age,
        int gender,
        String language,
        String status,
        boolean isBlocked
) {
    public static ExpectedUserInfo johnDoeRegistered() {
        return new ExpectedUserInfo(
                "John",
                "Doe",
                "30",
                1,
                "en",
                "registered",
                false
        );
    }
}
