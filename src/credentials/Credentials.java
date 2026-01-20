package credentials;

import enums.Roles;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Credentials {

    // klasa pomocnicza: jest tutaj po to zeby latwiej bylo uzywac mapy
    public static class UserData{
        private String password;
        private Roles role;

        public UserData(String password, Roles role){
            this.password = password;
            this.role = role;
        }

        public String getPassword() { return password; }
        public Roles getRole() { return role; }
    }

    private static final Map<String, UserData> userData = new HashMap<>();

    // inicjalizuje mape (bez sensu w konstruktorze bo przy kazdym wywolaniu bedzie mi tworzyc to samo)
    static{
        userData.put("user", new UserData("user123", Roles.USER));
        userData.put("admin", new UserData("admin123", Roles.ADMIN));
    }

    // jesli dane logowania sa prawidlowe to zwraca role danego uzytkownika
    public static Optional<Roles> checkCredentials(String login, String password) {
        UserData user = userData.get(login);
        if (user != null && user.getPassword().equals(password))
            return Optional.of(user.getRole());
        else return Optional.empty();
    }
}
