@echo off
echo ========================================
echo Ejecutando Sistema de Control de Gastos
echo ========================================
echo.

if not exist "bin\Main.class" (
    echo Error: El proyecto no esta compilado
    echo Ejecute primero: compilar.bat
    pause
    exit /b 1
)

echo Iniciando aplicacion...
echo.

java -cp bin Main

if errorlevel 1 (
    echo.
    echo Error al ejecutar la aplicacion
    pause
)
