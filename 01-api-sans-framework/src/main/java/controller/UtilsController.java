package controller;

public class UtilsController {
    // Cherche dans la query le filtre name : "name=Lucie" donne "Lucie".
    // Un autre filtre donne null.
    public static String readName(String query) {
        // 1 "name=lucie"
        // 3 "color=red"
        String[] filter = query.split("="); // ["name", "lucie"]
        // 1 ["name", "lucie"]
        // 3 ["color", "red"]
        if (filter[0].equals("name")) {
            return filter[1];
        }
        return null;
    }
}
