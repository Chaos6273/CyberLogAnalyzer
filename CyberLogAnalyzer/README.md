# CyberLog Analyzer

**CyberLog Analyzer** — консольное Java-приложение для чтения журналов событий, поиска подозрительной активности и формирования отчётов информационной безопасности. Учебный проект по Java OOP (SFT6207).

## Возможности
- Чтение и разбор журналов из `data/security.log` (формат `timestamp|TYPE|ip|username|details`).
- Поддержка `FAILED_LOGIN`, `SUCCESS_LOGIN`, `FILE_ACCESS`, `NETWORK`.
- Поиск по IP, имени пользователя и типу события.
- Обнаружение возможной Brute Force-атаки и аномально активных IP.
- Уровни критичности LOW / MEDIUM / HIGH / CRITICAL.
- Статистика событий, сортировка и экспорт отчётов в TXT.
- Сохранение загруженных событий в `data/events.db` (текстовый файл; без настоящей базы данных).
- Валидация ввода и собственные исключения.

## Требования
- JDK 17 или новее (проект компилируется на JDK 17+).
- VS Code с расширением **Extension Pack for Java**.
- Maven 3.8+ (для стандартной сборки и тестов).

## Запуск в VS Code
1. Распакуйте архив и откройте папку `CyberLogAnalyzer` в VS Code.
2. Установите Extension Pack for Java и убедитесь, что VS Code видит JDK 17+.
3. В терминале выполните `mvn clean package`.
4. Запустите `mvn exec:java`.

Если Maven не установлен, можно запустить без него из корня проекта командой `./run.sh` (Linux/macOS) или `run.bat` (Windows). Либо выполнить команды вручную:
```bash
mkdir -p out
# Linux/macOS
javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")
java -cp out kz.cyberlog.ui.Main
```
В Windows PowerShell (из корня проекта):
```powershell
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $sources
java -cp out kz.cyberlog.ui.Main
```

## Формат журнала
Одна запись на строку, поля разделены символом `|`:
```text
2026-11-21T08:15:00|FAILED_LOGIN|203.0.113.10|admin|Invalid password
```
Дата и время — ISO local date-time (`yyyy-MM-dd'T'HH:mm:ss`). В поле details нельзя использовать `|`. Пустые строки и строки, начинающиеся с `#`, игнорируются.

## Меню
1. Load log file
2. View all events
3. Search events
4. Detect suspicious activity
5. Analyze IP addresses
6. View security statistics
7. Generate security report
8. Save events
9. Exit

## ООП и критерии
- **Encapsulation:** поля моделей `private`, валидация конструкторов.
- **Inheritance / polymorphism:** `LogEntry → SecurityEvent → LoginEvent → FailedLoginEvent` и другие типы событий; вызов `getDescription()` через базовый тип.
- **Abstraction:** абстрактные `LogEntry`, `SecurityEvent`; интерфейсы `Analyzable` и `Exportable`.
- **Exceptions:** `InvalidLogException`, `LogFileException`.
- **Collections / Generics:** `List`, `Set`, `Map`, `Repository<T>`, `Comparable`, `Comparator`.
- **Stream API / lambdas:** фильтрация, группировка, сортировка и статистика в сервисах.
- **File I/O:** `Path`, `Files`, загрузка и сохранение.
- **Design pattern:** Strategy — взаимозаменяемые стратегии обнаружения угроз.

## Структура
```text
src/main/java/kz/cyberlog/
  model/       # модели событий и предупреждений
  repository/  # generic repository и хранилище событий
  service/     # парсер, анализ, стратегии, отчёты
  exceptions/  # пользовательские исключения
  ui/          # консольное меню и Main
data/          # демонстрационные журналы и сохранённые события
docs/          # UML и материалы защиты
````

## Разделение работы на троих
1. **Участник 1 — Model & OOP:** модели событий, абстракции, интерфейсы, исключения, UML.
2. **Участник 2 — Data & Repository:** парсер, чтение/запись файлов, generic repository, тестовые данные.
3. **Участник 3 — Analysis & UI:** стратегии обнаружения, статистика, отчёты, консольное меню и презентация.
Все участники должны уметь объяснить общую архитектуру, запуск и хотя бы один сквозной сценарий.

## Важное ограничение
Это учебный анализатор демонстрационных текстовых логов, а не SIEM/EDR промышленного уровня. Он не подключается к ОС или сети, не блокирует IP и не гарантирует обнаружение реальных атак. Срабатывания являются эвристическими и требуют проверки специалистом.
