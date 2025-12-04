@echo off
echo ========================================
echo Descargando Dependencias
echo ========================================
echo.

if not exist "lib" mkdir lib

echo Descargando JCalendar 1.4...
echo.

REM Descargar JCalendar usando PowerShell
powershell -Command "& {[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/com/toedter/jcalendar/1.4/jcalendar-1.4.jar' -OutFile 'lib\jcalendar-1.4.jar'}"

if exist "lib\jcalendar-1.4.jar" (
    echo.
    echo ========================================
    echo Descarga exitosa!
    echo ========================================
    echo.
    echo JCalendar se ha descargado en lib\jcalendar-1.4.jar
    echo Ahora puede ejecutar: compilar.bat
) else (
    echo.
    echo Error al descargar JCalendar
    echo.
    echo Por favor descargue manualmente desde:
    echo https://repo1.maven.org/maven2/com/toedter/jcalendar/1.4/jcalendar-1.4.jar
    echo.
    echo Y guardelo en: lib\jcalendar-1.4.jar
)

echo.
pause
