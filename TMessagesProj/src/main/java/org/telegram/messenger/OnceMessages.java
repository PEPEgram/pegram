package org.telegram.messenger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class OnceMessages {
    private static final HashMap<Long, List<String>> saved = new HashMap<>();

    public static void save(long chatId, String text) {
        if (text == null || text.isEmpty()) return;
        if (!saved.containsKey(chatId)) saved.put(chatId, new ArrayList<>());
        saved.get(chatId).add(text);
    }

    public static List<String> get(long chatId) {
        return saved.containsKey(chatId) ? saved.get(chatId) : new ArrayList<>();
    }

    public static void clear(long chatId) {
        saved.remove(chatId);
    }
}
