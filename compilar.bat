@echo off
echo ========================================
echo Compilando Sistema de Control de Gastos
echo ========================================
echo.

REM Crear directorios necesarios
if not exist "bin" mkdir bin
if not exist "datos" mkdir datos

echo Compilando clases...
echo.

REM Compilar modelo
echo Compilando modelo...
javac -d bin -encoding UTF-8 src\modelo\*.java
if errorlevel 1 (
    echo Error al compilar modelo
    pause
    exit /b 1
)

REM Compilar persistencia
echo Compilando persistencia...
javac -d bin -cp bin -encoding UTF-8 src\persistencia\*.java
if errorlevel 1 (
    echo Error al compilar persistencia
    pause
    exit /b 1
)

REM Compilar utilidades
echo Compilando utilidades...
javac -d bin -cp bin -encoding UTF-8 src\util\*.java
if errorlevel 1 (
    echo Error al compilar utilidades
    pause
    exit /b 1
)

REM Compilar vista
echo Compilando vista...
javac -d bin -cp bin -encoding UTF-8 src\vista\*.java
if errorlevel 1 (
    echo Error al compilar vista
    pause
    exit /b 1
)

REM Compilar Main
echo Compilando Main...
javac -d bin -cp bin -encoding UTF-8 src\Main.java
if errorlevel 1 (
    echo Error al compilar Main
    pause
    exit /b 1
)

echo.
echo ========================================
echo Compilacion exitosa!
echo ========================================
echo.
echo Para ejecutar la aplicacion use: ejecutar.bat
echo.
pause
