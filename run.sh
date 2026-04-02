#!/bin/bash

# Script para executar a API de Cadastro de Usuário - Linux/Unix/Mac
# =========================================================

echo "=============================================="
echo "API de Cadastro de Usuário - Spring Boot 3.x"
echo "=============================================="
echo ""

# Verificar se Java está instalado
if ! command -v java &> /dev/null; then
    echo "ERROR: Java não encontrado!"
    echo "Por favor, instale o JDK 17+ e configure a variavel JAVA_HOME."
    exit 1
fi

echo "Java version:"
java -version

# Verificar se Maven está instalado
if ! command -v mvn &> /dev/null; then
    echo ""
    echo "WARNING: Maven não encontrado!"
    echo "Alternativas:"
    echo "  - Execute 'mvnw' se existir no diretório do projeto"
    echo "  - Instale o Maven de https://maven.apache.org/download.cgi"
    echo ""

    # Tentar compilar diretamente com javac se não houver Maven
    echo "Tentando compilar manualmente sem Maven..."
    if [ ! -f target/user-api-1.0.0.jar ]; then
        echo "Para usar a API, você precisa primeiro compilar o projeto."
        echo "Instale o Maven e execute: mvn clean package"
        exit 1
    fi
else
    echo ""
    echo "Maven encontrado:"
    mvn -version
fi

echo ""
echo "Configuracao do projeto verificada..."
echo ""

# Limpar e compilar o projeto (se Maven estiver disponível)
if command -v mvn &> /dev/null; then
    echo "Limpando e compilando projeto..."
    mvn clean package -DskipTests

    if [ $? -ne 0 ]; then
        echo ""
        echo "ERROR: Falha na compilacao!"
        echo "Verifique se ha erros no build acima."
        exit 1
    fi
fi

echo ""
echo "Build realizado com sucesso!"
echo ""
echo "Iniciando aplicacao..."
echo ""

# Executar a aplicação
java -jar target/user-api-1.0.0.jar

if [ $? -ne 0 ]; then
    echo ""
    echo "ERROR: Falha ao iniciar a aplicação!"
    exit 1
fi
