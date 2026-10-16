# LARP — Android-приложение

Пародийный toggle в духе Cloudflare WARP с нижней шторкой «Режим маскировки».
Дизайн-референс — [`../larp.html`](../larp.html) (плоский стиль, 4 состояния).
Параллельно в проект заложен настоящий VPN-движок: **AmneziaWG** (`tunnel-release.aar`),
на этапах C–D тумблер будет переключён с демо-сценария на реальный туннель.

> **Текущий статус (этап A закрыт, базлайн восстановлен)**: UI по `larp.html` работает,
> импорт WG/AWG-конфигов в память — работает, **реального туннеля ещё нет** — тумблер
> крутит демонстрационный сценарий `off → checking → connecting → on` существующего
> режима WARP. Это осознанное состояние базлайна, а не «притворство, что работает».

## Содержание

```
android/
├─ app/
│  ├─ build.gradle.kts            — подключён libs/tunnel-release.aar (AmneziaWG)
│  ├─ libs/tunnel-release.aar     — Go-ядро AWG 3.0.1 + Java-обвязка, все 4 ABI
│  └─ src/main/
│     ├─ AndroidManifest.xml      — .LarpApp, .MainActivity; VpnService мержится из AAR
│     ├─ java/ru/larp/warp/
│     │  ├─ MainActivity.kt       — edge-to-edge, навигация (main / settings)
│     │  ├─ LarpApp.kt            — Application (на этапе D — инициализация движков)
│     │  ├─ data/Profile.kt       — модель импортированного профиля
│     │  └─ ui/
│     │     ├─ theme/             — палитра larp.html, типографика, тема
│     │     └─ main/
│     │        ├─ LarpViewModel.kt   — состояние тумблера, режимы, статы, профили, импорт
│     │        ├─ MainScreen.kt      — главный экран (лого, тумблер, статусы, карточки)
│     │        ├─ Chrome.kt          — верхняя панель (бренд, «?», бургер → настройки)
│     │        ├─ BigToggle.kt       — плоский тумблер 194×97, рычаг 81, ход 97
│     │        ├─ LarpLogo.kt        — полосатый текстовый логотип (repeating-linear-gradient)
│     │        ├─ MaskSheet.kt       — перетягиваемая шторка «Режим маскировки» (код сохранён, временно скрыта с экрана)
│     │        └─ SettingsScreen.kt  — кастомный экран конфигурации: тактильные карточки импорта (файл/буфер), список туннелей с бейджами AWG/WG и чистыми именами
│     └─ res/                     — строки, цвета, тема, vector-иконка
├─ gradle/libs.versions.toml     — version catalog
└─ settings.gradle.kts
```

## Соответствие larp.html

| larp.html                          | Kotlin                                   |
|------------------------------------|------------------------------------------|
| `data-s="off/checking/connecting/on"` | `ToggleState` в `LarpViewModel`       |
| тайминги 1200 мс / 2600 мс         | `viewModelScope.launch { delay(...) }`   |
| `cubic-bezier(.3,.9,.3,1)`         | `LarpEasing` (ui/theme/Type.kt)          |
| полосатое лого (background-clip)   | `TextStyle(brush = ...)` в `LarpLogo.kt` |
| карточки статов + `.bar`           | `StatsCards` / `BelievabilityCard`       |
| bottom-sheet с drag и peek         | `MaskSheet.kt` (Animatable + drag)       |
| режимы маскировки (4 шт., роли)    | `MaskMode` + `modes` в `LarpViewModel`   |
| настройки/импорт (из index.html)   | `SettingsScreen.kt` — бургер ведёт туда  |

## Отличия от референса (осознанные)

- Шторка режимов (`MaskSheet.kt`) временно убрана с экрана по решению пользователя
  (компонент сохранён в репозитории для будущего редизайна).
- Роли маскировки теперь выдаются случайно из расширенной сатирической базы
  (класс `Roles.kt`), куда вошли все 10 эталонных ролей из `larp.html` плюс сотни
  образов на тему блокировок РКН/ТСПУ, мема «движуха», чебурнета, Верхнего Ларса,
  иноагентов и рунета. Старые нейтральные заглушки из `index.html` удалены.
- Бургер в `larp.html` никуда не ведёт — здесь он открывает экран настроек
  (импорт `.conf` и список профилей).

## Известные ограничения

- Профили и активный профиль живут в `MutableStateFlow` и **не персистятся**
  (DataStore в каталоге есть — подключим на этапе C). Рабочие конфиги и секреты
  в репозиторий не попадают по определению.
- «Правдоподобность», байты и роли — демонстрационные величины демо-режима;
  на этапах C–D они будут заменены реальными метриками движка или убраны.
- Никакой сетевой активности и произвольного исполнения кода из конфигов нет:
  импорт валидирует только наличие секций `[Interface]`/`[Peer]`.

## Сборка

### Android Studio (проще всего)

1. `File → Open` → папка `android/`.
2. Студия подставит `local.properties` и скачает Gradle 8.11.1 + зависимости.
3. `Run ▶`.

### Из командной строки

Нужны JDK 17 и Android SDK (`ANDROID_HOME` или `sdk.dir` в `local.properties`).

```bash
cd android
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

## Про AAR (awg-upstream)

`tunnel-release.aar` обновлён до **AmneziaWG 3.1** (нативное ядро `amneziawg-go v3.1.20260814`
+ Java-обвязка v3.1.4, лицензия Apache-2.0).
Поддерживаются все параметры AWG 3.1: `RandomTrailers`, `DisableCookies`, `I1`–`I4`, `H1`–`H4`,
`Jc`/`Jmin`/`Jmax`, `S1`/`S2`, `RekeyTimeout`, `RejectAfterTime`.
Новый конфиг с параметрами 3.1 теперь парсится и передаётся в ядро без ошибок.
