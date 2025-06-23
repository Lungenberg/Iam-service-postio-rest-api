package com.post_hub.iam_service.model.constants;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ApiConstants {

    public static final String UNDEFINED = "undefined";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_WHITE = "\u001B[37m";
    // разрыв строки
    public static final String BREAK_LINE = System.lineSeparator();
    public static final String TIME_ZONE_PACKAGE_NAME = "com.post_hub.timezone";
}
