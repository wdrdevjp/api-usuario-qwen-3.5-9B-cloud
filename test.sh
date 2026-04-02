#!/bin/bash

# Script para testar a API de Cadastro de Usuário
# =========================================================

echo "=============================================="
echo "Testando API de Cadastro de Usuário"
echo "=============================================="
echo ""

BASE_URL="${BASE_URL:-http://localhost:8080}"
API_BASE="${BASE_URL}/api/users"

echo "Base URL da API: $BASE_URL"
echo ""

# Tarefa 1: Criar primeiro usuário
echo "[TESTE 1] Criando primeiro usuário..."
curl -s -w "\nHTTP Status: %{http_code}\n" -X POST \
    -H "Content-Type: application/json" \
    -d '{"name":"Joao Silva","email":"joao@email.com"}' \
    "$API_BASE" | python3 -m json.tool 2>/dev/null || curl -s \
    -X POST \
    -H "Content-Type: application/json" \
    -d '{"name":"Joao Silva","email":"joao@email.com"}' \
    "$API_BASE"
echo ""
echo "---"
echo ""

# Tarefa 2: Criar usuário com email duplicado (deve falhar)
echo "[TESTE 2] Tentando criar usuário com email duplicado..."
curl -s -w "\nHTTP Status: %{http_code}\n" -X POST \
    -H "Content-Type: application/json" \
    -d '{"name":"Maria Silva","email":"joao@email.com"}' \
    "$API_BASE" | python3 -m json.tool 2>/dev/null || curl -s \
    -X POST \
    -H "Content-Type: application/json" \
    -d '{"name":"Maria Silva","email":"joao@email.com"}' \
    "$API_BASE"
echo ""
echo "---"
echo ""

# Tarefa 3: Buscar usuário criado
echo "[TESTE 3] Buscando usuário criado..."
curl -s -w "\nHTTP Status: %{http_code}\n" \
    "http://localhost:8080/api/users/1" | python3 -m json.tool 2>/dev/null || curl -s \
    "http://localhost:8080/api/users/1"
echo ""
echo "---"
echo ""

# Tarefa 4: Testar validação - email inválido
echo "[TESTE 4] Testando validacao - email invalido..."
curl -s -w "\nHTTP Status: %{http_code}\n" -X POST \
    -H "Content-Type: application/json" \
    -d '{"name":"Teste Silva","email":"not-an-email"}' \
    "$API_BASE" | python3 -m json.tool 2>/dev/null || curl -s \
    -X POST \
    -H "Content-Type: application/json" \
    -d '{"name":"Teste Silva","email":"not-an-email"}' \
    "$API_BASE"
echo ""
echo "---"
echo ""

# Tarefa 5: Testar validação - campo vazio
echo "[TESTE 5] Testando validacao - email vazio..."
curl -s -w "\nHTTP Status: %{http_code}\n" -X POST \
    -H "Content-Type: application/json" \
    -d '{"name":"Teste Silva","email":""}' \
    "$API_BASE" | python3 -m json.tool 2>/dev/null || curl -s \
    -X POST \
    -H "Content-Type: application/json" \
    -d '{"name":"Teste Silva","email":""}' \
    "$API_BASE"
echo ""
echo "---"
echo ""

# Tarefa 6: Criar segundo usuário válido
echo "[TESTE 6] Criando segundo usuário..."
curl -s -w "\nHTTP Status: %{http_code}\n" -X POST \
    -H "Content-Type: application/json" \
    -d '{"name":"Ana Souza","email":"ana@email.com"}' \
    "$API_BASE" | python3 -m json.tool 2>/dev/null || curl -s \
    -X POST \
    -H "Content-Type: application/json" \
    -d '{"name":"Ana Souza","email":"ana@email.com"}' \
    "$API_BASE"
echo ""
echo "---"
echo ""

# Tarefa 7: Listar ambos os usuários
echo "[TESTE 7] Verificando se ambos os usuários foram criados..."
echo "Usuario 1:"
curl -s "http://localhost:8080/api/users/1" | python3 -m json.tool 2>/dev/null || curl -s \
    "http://localhost:8080/api/users/1"
echo ""
echo "Usuario 2:"
curl -s "http://localhost:8080/api/users/2" | python3 -m json.tool 2>/dev/null || curl -s \
    "http://localhost:8080/api/users/2"
echo ""
echo "---"
echo ""

echo "=============================================="
echo "Testes concluidos!"
echo "=============================================="
