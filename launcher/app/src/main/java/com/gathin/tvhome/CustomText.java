package com.gathin.tvhome;

/** Custom channel strings follow the system locale: Spanish, otherwise English. */
public final class CustomText {
    private CustomText() {}
    public static boolean spanish() { return "es".equalsIgnoreCase(java.util.Locale.getDefault().getLanguage()); }
    public static String tr(String es, String en) { return spanish() ? es : en; }
    public static java.util.Locale locale() { return spanish() ? new java.util.Locale("es", "ES") : java.util.Locale.ENGLISH; }
}
