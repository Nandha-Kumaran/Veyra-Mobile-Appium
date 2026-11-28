package com.veyra.mobile.data;

public record Address(String fullName, String line1, String line2, String city,
                      String state, String zip, String country) {

    public static Address sample() {
        return new Address("Rebecca Winter", "Mandorley 112", "Entrance 1",
                "Truro", "Cornwall", "89750", "United Kingdom");
    }
}
