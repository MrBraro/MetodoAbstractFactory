@echo off
chcp 65001 >nul
echo Compilando el proyecto...
javac -encoding UTF-8 -d bin -sourcepath src src/controller/Aplicacion.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo Compilación exitosa!
    echo.
    echo Ejecutando la aplicación...
    echo.
    java -Dfile.encoding=UTF-8 -cp bin controller.Aplicacion
) else (
    echo.
    echo Error en la compilación.
    pause
)
