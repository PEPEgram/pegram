package org.telegram.messenger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DeletedMessages {
    private static final HashMap<Long, List<String>> storage = new HashMap<>();

    public static void save(long chatId, String text) {
        if (!storage.containsKey(chatId)) storage.put(chatId, new ArrayList<>());
        storage.get(chatId).add(text);
    }

    public static List<String> get(long chatId) {
        return storage.containsKey(chatId) ? storage.get(chatId) : new ArrayList<>();
    }

    public static void clear(long chatId) {
        storage.remove(chatId);
    }
}
