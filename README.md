# tsQad

Автотесты на Java + Selenide для проверки UI-сценариев личного кабинета (подключение к уже открытому Chrome через remote debugging).

## Тест-кейсы

* `HideAccountStateTest` — автотест **TC-08** в соответствии с таблицей тестирования: проверка скрытия балансов, сохранения состояния после обновления страницы, перехода в «Кошелёк» (`/app/wallet`) и возврата кнопкой «Назад».

## Подготовка и запуск

1. Запусти Google Chrome через командную строку (CMD) с remote debugging:
   ```cmd
   "C:\Program Files\Google\Chrome\Application\chrome.exe" --remote-debugging-port=9222 --user-data-dir="C:\chrome-debug-profile"

2. Авторизуйся в Сбербанке любым доступным способом и убедись, что счета видны на главной странице.

3. Запусти HideAccountStateTest из IntelliJ IDEA или через Maven.