# Endpoints do Banco Digital - Comandos cURL

Base URL: `http://localhost:8080`

---

## 🔵 CLIENTES

### 1. Criar Cliente (POST)
```bash
curl -X POST http://localhost:8080/clientes \
  -H "Content-Type: application/json" \
  -d "{\"nome\": \"João Silva\", \"cpf\": \"123.456.789-00\"}"
```

### 2. Listar Todos os Clientes (GET)
```bash
curl -X GET http://localhost:8080/clientes
```

### 3. Buscar Cliente por ID (GET)
```bash
curl -X GET http://localhost:8080/clientes/1
```

---

## 💰 CONTAS

### 4. Criar Conta (POST)
```bash
curl -X POST http://localhost:8080/contas \
  -H "Content-Type: application/json" \
  -d "{\"numero\": \"12345-6\", \"saldo\": 1000.00, \"cliente\": {\"id\": 1}}"
```

### 5. Listar Todas as Contas (GET)
```bash
curl -X GET http://localhost:8080/contas
```

### 6. Buscar Conta por ID (GET)
```bash
curl -X GET http://localhost:8080/contas/1
```

---

## 💳 CARTÕES

### 7. Criar Cartão (POST)
```bash
curl -X POST http://localhost:8080/cartoes \
  -H "Content-Type: application/json" \
  -d "{\"numero\": \"1234-5678-9012-3456\", \"limite\": 5000.00, \"conta\": {\"id\": 1}}"
```

### 8. Listar Todos os Cartões (GET)
```bash
curl -X GET http://localhost:8080/cartoes
```

### 9. Buscar Cartão por ID (GET)
```bash
curl -X GET http://localhost:8080/cartoes/1
```

---

## 🛡️ SEGUROS

### 10. Criar Seguro (POST)
```bash
curl -X POST http://localhost:8080/seguros \
  -H "Content-Type: application/json" \
  -d "{\"tipo\": \"Vida\", \"valor\": 500.00, \"cliente\": {\"id\": 1}}"
```

### 11. Listar Todos os Seguros (GET)
```bash
curl -X GET http://localhost:8080/seguros
```

### 12. Buscar Seguro por ID (GET)
```bash
curl -X GET http://localhost:8080/seguros/1
```

---

## 📝 Notas para o Postman:

1. **Base URL**: Configure a variável de ambiente `{{baseUrl}}` como `http://localhost:8080`

2. **Headers**: Para requisições POST, adicione o header:
   - `Content-Type: application/json`

3. **Body**: Para requisições POST, use o formato JSON (raw) no body

4. **IDs**: Substitua os IDs nos exemplos (como `/1`) pelos IDs reais retornados pelas requisições POST

---

## 🔄 Ordem Recomendada de Teste:

1. Primeiro, crie um Cliente (POST /clientes)
2. Depois, crie uma Conta associada ao Cliente (POST /contas)
3. Em seguida, crie um Cartão associado à Conta (POST /cartoes)
4. Por fim, crie um Seguro associado ao Cliente (POST /seguros)
5. Use os endpoints GET para listar e buscar os recursos criados

