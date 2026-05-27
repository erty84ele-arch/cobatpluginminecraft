if (combatTime.containsKey(player.getUniqueId())) {
            setItemCooldown(player, Material.TOTEM_OF_UNDYING, 5);
        }
    }

    // --- ИНТЕРФЕЙС БОССБАРА ---

    private void updateBossBar(Player player, int timeLeft) {
        UUID uuid = player.getUniqueId();
        float progress = (float) timeLeft / COMBAT_DURATION;
        if (progress > 1.0f) progress = 1.0f;
        if (progress < 0.0f) progress = 0.0f;

        Component title = MiniMessage.miniMessage().deserialize(
                "<red><bold>РЕЖИМ БОЯ</bold> <gray>• <gold>Осталось: <white>" + timeLeft + "с"
        );

        BossBar bossBar = combatBars.get(uuid);
        if (bossBar == null) {
            bossBar = BossBar.bossBar(title, progress, BossBar.Color.RED, BossBar.Overlay.PROGRESS);
            player.showBossBar(bossBar);
            combatBars.put(uuid, bossBar);
        } else {
            bossBar.name(title);
            bossBar.progress(progress);
        }
    }

    private void removeBossBar(UUID uuid, Player player) {
        BossBar bossBar = combatBars.remove(uuid);
        if (bossBar != null && player != null) {
            player.hideBossBar(bossBar);
        }
    }
}
