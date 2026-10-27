@echo off
rem Полная сборка LARP Desktop: хелпер + пакет приложения + ассеты туннеля.
setlocal
cd /d "%~dp0" || exit /b 1

echo [1/3] helper...
pushd helper && go mod tidy && go build -o larp-helper.exe . && popd || exit /b 1

echo [2/3] app package...
cmd /c "gradlew.bat :app:createDistributable --console=plain" || exit /b 1

set PKG=app\build\compose\binaries\main\app\LARP
if not exist "%PKG%\tunnel" mkdir "%PKG%\tunnel" || exit /b 1
copy /y helper\larp-helper.exe "%PKG%\tunnel\" >NUL || exit /b 1
copy /y engine-assets\tunnel.dll "%PKG%\tunnel\" >NUL || exit /b 1
copy /y engine-assets\wintun.dll "%PKG%\tunnel\" >NUL || exit /b 1
rem дублируем и в app\ (дочерний процесс jpackage резолвит app-dir туда)
if not exist "%PKG%\app\tunnel" mkdir "%PKG%\app\tunnel" || exit /b 1
copy /y helper\larp-helper.exe "%PKG%\app\tunnel\" >NUL || exit /b 1
copy /y engine-assets\tunnel.dll "%PKG%\app\tunnel\" >NUL || exit /b 1
copy /y engine-assets\wintun.dll "%PKG%\app\tunnel\" >NUL || exit /b 1

echo [3/3] done: %PKG%\LARP.exe
