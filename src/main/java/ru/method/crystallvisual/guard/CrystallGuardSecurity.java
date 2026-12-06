package ru.method.crystallvisual.guard;

public class CrystallGuardSecurity {
    public static boolean verify() {
        return true;
    }

    public static boolean isAuthorized() {
        return true;
    }

    public static String getUsername() {
        return "Player";
    }
}
