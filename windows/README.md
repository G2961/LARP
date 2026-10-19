# LARP для Windows

Генератор WARP-профиля с обходом блокировок (тот же, что в Android-версии):
регистрация в Cloudflare, junk-параметры AmneziaWG, пресеты DNS-резолверов.

Туннель на Windows поднимает **официальный клиент AmneziaWG** — приложение
генерирует конфиг, клиент подключает.

## Сборка

```sh
cd windows
gradlew.bat :app:createDistributable
```

Результат: `app/build/compose/binaries/main/app/LARP/` (LARP.exe + собственное JRE).

## Как подключиться

1. Установи клиент AmneziaWG для Windows: https://amnezia.org/downloads
2. Запусти LARP.exe → «Создать WARP-профиль».
3. Выбери DNS-резолвер (Comss.one / GeoHide / AstraCat / нейтральный).
4. «Экспортировать конфиг на рабочий стол» → LARP-warp.conf.
5. В клиенте AmneziaWG: Import tunnel(s) from file → LARP-warp.conf → Connect.

Приложение ничего не устанавливает в систему: только генерирует текст конфига.
