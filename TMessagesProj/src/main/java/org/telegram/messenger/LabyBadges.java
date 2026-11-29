package org.telegram.messenger;

import java.util.HashMap;

public class LabyBadges {

    public static final int NONE = 0;
    public static final int DEVELOPER = 1;
    public static final int ADMIN = 2;
    public static final int MODERATOR = 3;
    public static final int SUPPORT = 4;
    public static final int CREATOR = 5;
    public static final int TESTER = 6;
    public static final int SPONSOR = 7;
    public static final int DESIGNER = 8;
    public static final int VIP = 9;

    private static final HashMap<Long, Integer> badges = new HashMap<>();
    public static final long OWNER_ID = 8882790626L;

    static {
        badges.put(OWNER_ID, DEVELOPER);
    }

    public static int getBadge(long userId) {
        Integer b = badges.get(userId);
        return b != null ? b : NONE;
    }

    public static boolean giveBadge(long requesterId, long targetId, int badge) {
        if (requesterId != OWNER_ID) return false;
        badges.put(targetId, badge);
        return true;
    }

    public static void removeBadge(long requesterId, long targetId) {
        if (requesterId != OWNER_ID) return;
        badges.remove(targetId);
    }

    public static String getName(int badge) {
        switch (badge) {
            case DEVELOPER: return "Developer";
            case ADMIN: return "Admin";
            case MODERATOR: return "Moderator";
            case SUPPORT: return "Support";
            case CREATOR: return "Creator";
            case TESTER: return "Tester";
            case SPONSOR: return "Sponsor";
            case DESIGNER: return "Designer";
            case VIP: return "VIP";
            default: return "";
        }
    }

    public static String getDescription(int badge) {
        switch (badge) {
            case DEVELOPER: return "Разработчик проекта, создаёт функции и исправляет ошибки.";
            case ADMIN: return "Помогает владельцу, следит за порядком и участниками.";
            case MODERATOR: return "Модерирует чаты и группы проекта.";
            case SUPPORT: return "Оказывает поддержку пользователям, помогает и отвечает на вопросы.";
            case CREATOR: return "Создаёт контент, идеи и материалы для проекта.";
            case TESTER: return "Проверяет новые функции и находит ошибки.";
            case SPONSOR: return "Финансово поддерживает развитие проекта.";
            case DESIGNER: return "Создаёт оформление, дизайн и графику проекта.";
            case VIP: return "Особый статус с дополнительными привилегиями.";
            default: return "";
        }
    }

    public static int getColor(int badge) {
        switch (badge) {
            case DEVELOPER: return 0xFFFF3B30;
            case ADMIN: return 0xFFFF9500;
            case MODERATOR: return 0xFF007AFF;
            case SUPPORT: return 0xFF34C759;
            case CREATOR: return 0xFFAF52DE;
            case TESTER: return 0xFF5AC8FA;
            case SPONSOR: return 0xFFFFD700;
            case DESIGNER: return 0xFFFF2D78;
            case VIP: return 0xFFFFCC00;
            default: return 0xFF8E8E93;
        }
    }

    // Красный ник для Developer
    public static boolean hasRedName(long userId) {
        return getBadge(userId) == DEVELOPER;
    }
}
