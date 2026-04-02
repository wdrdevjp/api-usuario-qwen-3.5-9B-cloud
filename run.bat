@echo off
REM Script para executar a API de Cadastro de Usuário - Windows (CMD)
REM =========================================================

echo ==========================================
echo API de Cadastro de Usuário - Spring Boot 3.x
echo ==========================================
echo.

REM Verificar se Java está instalado
where java >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Java não encontrado no PATH!
    echo Por favor, instale o JDK 17+ ou configure a variavel JAVA_HOME.
    pause
    exit /b 1
)

REM Verificar se Maven está instalado
where mvn >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo Mando: Maven não encontrado no PATH!
    echo Alternativa: Execute 'mvnw.cmd' se existir, ou instale o Maven.
    pause
    exit /b 1
)

echo Configuracao do projeto verificada...
echo.

REM Limpar e compilar o projeto
echo Limpando e compilando projeto...
call mvn clean package -DskipTests

if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Falha na compilacao!
    echo Verifique se ha erros no build anterior acima.
    pause
    exit /b 1
)

echo.
echo Build realizado com sucesso!
echo.
echo Iniciando aplicacao...
echo.

REM Executar a aplicacao
java -jar target/user-api-1.0.0.jar

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERROR: Falha ao iniciar a applicacao!
    pause
) else (
    echo.
    echo Aplicacao finalizada ou encerrada pelo usuario.
)
