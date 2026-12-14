@echo off
chcp 65001 >nul
setlocal
cd /d "%~dp0"

echo ========================================
echo   SISTEMA DE RESERVAS - PROJETO POO
echo ========================================
echo.

where javac >nul 2>nul
if errorlevel 1 (
    echo ERRO: O compilador Java (javac) nao foi encontrado.
    echo Instale um JDK e configure o PATH do Windows.
    echo.
    pause
    exit /b 1
)

where java >nul 2>nul
if errorlevel 1 (
    echo ERRO: O Java nao foi encontrado no PATH do Windows.
    echo Instale um JDK e configure o PATH.
    echo.
    pause
    exit /b 1
)

if not exist "scr" (
    echo ERRO: A pasta scr nao foi encontrada.
    echo Coloque este arquivo .bat na pasta principal do projeto,
    echo no mesmo nivel da pasta scr.
    echo.
    pause
    exit /b 1
)

if not exist "out" mkdir "out"
if exist "fontes_temp.txt" del "fontes_temp.txt"

for /r "scr" %%F in (*.java) do echo "%%F" >> "fontes_temp.txt"

if not exist "fontes_temp.txt" (
    echo ERRO: Nenhum arquivo Java foi encontrado em scr.
    pause
    exit /b 1
)

echo Compilando o projeto...
javac -encoding UTF-8 -d out @fontes_temp.txt
set "COMPILACAO=%errorlevel%"
del "fontes_temp.txt" >nul 2>nul

if not "%COMPILACAO%"=="0" (
    echo.
    echo ERRO: A compilacao falhou. Verifique as mensagens acima.
    pause
    exit /b %COMPILACAO%
)

echo.
echo Compilacao concluida! Iniciando o sistema...
echo.
java -cp out br.edu.ifpe.reservas.app.App

echo.
echo Programa encerrado.
pause
endlocal
