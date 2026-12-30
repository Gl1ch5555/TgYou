# Полный каталог мест для хуков

Сгенерировано `hook_scan.py --catalog`. Каждый метод можно перехватить: `api.hook_by_name(класс, имя, before, after, replace)`.
Для вложенных классов имя через `$` (так его понимает Java). Приватные методы не включены. Классификация эвристическая.

Машинный вид: [hooks.json](hooks.json) (поля: class, method, params, returns, kind, category, static).

| Вид | Категория | Методов | Файл |
|---|---|---|---|
| function | call | 574 | [function_call.md](function_call.md) |
| function | chat | 812 | [function_chat.md](function_chat.md) |
| function | dialogs | 30 | [function_dialogs.md](function_dialogs.md) |
| function | emoji | 170 | [function_emoji.md](function_emoji.md) |
| function | login | 72 | [function_login.md](function_login.md) |
| function | media | 1455 | [function_media.md](function_media.md) |
| function | network | 2499 | [function_network.md](function_network.md) |
| function | notifications | 164 | [function_notifications.md](function_notifications.md) |
| function | other | 6783 | [function_other.md](function_other.md) |
| function | profile | 73 | [function_profile.md](function_profile.md) |
| function | settings | 229 | [function_settings.md](function_settings.md) |
| function | stories | 303 | [function_stories.md](function_stories.md) |
| function | theme | 522 | [function_theme.md](function_theme.md) |
| visual | call | 955 | [visual_call.md](visual_call.md) |
| visual | chat | 2477 | [visual_chat.md](visual_chat.md) |
| visual | dialogs | 405 | [visual_dialogs.md](visual_dialogs.md) |
| visual | emoji | 1474 | [visual_emoji.md](visual_emoji.md) |
| visual | login | 264 | [visual_login.md](visual_login.md) |
| visual | media | 3298 | [visual_media.md](visual_media.md) |
| visual | network | 72 | [visual_network.md](visual_network.md) |
| visual | notifications | 67 | [visual_notifications.md](visual_notifications.md) |
| visual | other | 17199 | [visual_other.md](visual_other.md) |
| visual | profile | 684 | [visual_profile.md](visual_profile.md) |
| visual | settings | 453 | [visual_settings.md](visual_settings.md) |
| visual | stories | 2149 | [visual_stories.md](visual_stories.md) |
| visual | theme | 3382 | [visual_theme.md](visual_theme.md) |
