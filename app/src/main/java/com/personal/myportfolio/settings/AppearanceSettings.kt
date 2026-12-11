package com.personal.myportfolio.settings

enum class AppearanceMode(val persianTitle: String) {
    SYSTEM("مطابق سیستم"),
    LIGHT("روشن"),
    DARK("تاریک")
}

enum class AppPalette(val persianTitle: String) {
    EMERALD("زمردی"),
    INDIGO("نیلی"),
    OCEAN("آبی اقیانوسی"),
    SUNSET("غروب"),
    ROSE("رزگلد"),
    GRAPHITE("گرافیتی")
}

data class AppearanceSettings(
    val mode: AppearanceMode = AppearanceMode.SYSTEM,
    val palette: AppPalette = AppPalette.EMERALD
)
