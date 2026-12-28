[English version](README.md)

## Telegram для Android

[Telegram](https://telegram.org) это мессенджер с упором на скорость и безопасность. Быстрый, простой и бесплатный.
В этом репозитории лежит официальный исходный код [Telegram для Android](https://play.google.com/store/apps/details?id=org.telegram.messenger).

## Создание своего приложения Telegram

Мы рады, что разработчики используют наш API и исходный код для своих приложений на нашей платформе.
Сейчас мы просим всех разработчиков о нескольких вещах.

1. [**Получите собственный api_id**](https://core.telegram.org/api/obtaining_api_id) для своего приложения.
2. Пожалуйста, **не** называйте своё приложение Telegram, а если называете, дайте пользователям понять, что оно неофициальное.
3. Пожалуйста, **не** используйте наш стандартный логотип (белый бумажный самолётик в синем круге) как логотип своего приложения.
3. Изучите наши [**рекомендации по безопасности**](https://core.telegram.org/mtproto/security_guidelines) и бережно обращайтесь с данными и приватностью своих пользователей.
4. Помните, что по условиям лицензий нужно публиковать и **свой** код тоже.

### Документация по API и протоколу

Руководства по Telegram API: https://core.telegram.org/api

Руководства по протоколу MTProto: https://core.telegram.org/mtproto

### Руководство по сборке

**Примечание**: чтобы работали [воспроизводимые сборки](https://core.telegram.org/reproducible-builds), в репозитории лежат заглушки release.keystore и google-services.json, а переменные в BuildVars.java уже заполнены. Перед публикацией своих APK замените все эти файлы на свои.

Понадобятся Android Studio 2025.1.4, Android NDK 27.2.12479018 и Android SDK 36.

1. Склонируйте исходный код Telegram вместе с подмодулями:
   ```bash
   git clone --recursive --shallow-submodules https://github.com/DrKLO/Telegram.git Telegram
   ```
   Если забыли флаг `--recursive`, перейдите в каталог `Telegram` и выполните:
   ```bash
   git submodule init && git submodule update --init --recursive --depth=1
   ```
2. Скопируйте свой release.keystore в TMessagesProj/config
3. Заполните RELEASE_KEY_PASSWORD, RELEASE_KEY_ALIAS и RELEASE_STORE_PASSWORD в gradle.properties, чтобы получить доступ к своему release.keystore
4. Зайдите на https://console.firebase.google.com/, создайте два Android-приложения с идентификаторами org.telegram.messenger и org.telegram.messenger.beta, включите firebase messaging и скачайте google-services.json, который нужно скопировать в ту же папку, где лежит TMessagesProj.
5. Откройте проект в Studio (его нужно именно открыть, а НЕ импортировать).
6. Заполните значения в TMessagesProj/src/main/java/org/telegram/messenger/BuildVars.java: рядом с каждой переменной есть ссылка, где получить нужные данные.
7. Теперь можно собирать Telegram.

### Локализация

Все переводы мы перенесли на https://translations.telegram.org/en/android/. Пользуйтесь этим сайтом.
