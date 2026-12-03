package config;

import java.time.LocalDate;

public class TestData {

    public static final String PASSWORD = "12345";
    public static final String FIRST_NAME = "Alexander";
    public static final String LOGIN = "ninja";
    public static final String WRONG_LOGIN = "abcdefghijklmn";
    public static final String WRONG_PASSWORD = "1";
    public static final String FIRST_NAME_FOR_CREATION = "Alex";

    public static final String FIRST_NAME_FOR_ORDER = "Naruto";
    public static final String LAST_NAME_FOR_ORDER = "Uchiha";
    public static final String ADDRESS_FOR_ORDER = "Konoha, 142 apt.";
    public static final String METRO_STATION_FOR_ORDER = "4";
    public static final String PHONE_FOR_ORDER = "+7 800 355 35 35";
    public static final int RENT_TIME_FOR_ORDER = 5;
    public static final String COMMENT_FOR_ORDER = "Saske, come back to Konoha";

    public static String getDeliveryDate() {
        return LocalDate.now().plusDays(1).toString();
    }

}