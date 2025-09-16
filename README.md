# 🏧 **ATM BFF - Backend for Frontend ATM**

## 🎯 **Descripción**

**Backend for Frontend (BFF) especializado para cajeros automáticos** del Banco XYZ. Optimizado para proporcionar **solo información crítica y operaciones esenciales** con máxima velocidad y seguridad para transacciones ATM.

## ✅ **Características del ATM BFF**

### 🏧 **Optimizado para ATM**
- ✅ **Datos críticos únicamente**: Solo balance y operaciones básicas
- ✅ **Velocidad máxima**: Respuestas en < 100ms
- ✅ **Seguridad reforzada**: Validaciones adicionales para ATM
- ✅ **Transacciones atómicas**: Garantía de integridad

### 🔐 **Seguridad ATM**
- ✅ **JWT Authentication**: Tokens específicos para canal ATM
- ✅ **Role-based Access**: `ROLE_ATM` con permisos mínimos
- ✅ **Transaction Security**: Validaciones de PIN y límites

## 🚀 **Inicio Rápido**

### Prerrequisitos
- **Java 17+**
- **Maven 3.9+**
- **Backend_03 ejecutándose** (puerto 8084)

### Ejecutar ATM BFF
```bash
cd atm-bff
./mvnw spring-boot:run
```

**Puerto por defecto**: `8083`

### Verificar Health Check
```bash
curl http://localhost:8083/actuator/health
```

## 🔑 **Autenticación**

### Obtener Token para ATM
```bash
curl -X POST http://localhost:8084/auth/token \
  -H "Content-Type: application/json" \
  -d '{"username":"atm","password":"atm123"}'
```

### Usar Token en Requests
```bash
curl -H "Authorization: Bearer <TOKEN>" \
  http://localhost:8083/atm/accounts/124/balance
```

## 📊 **Endpoints ATM BFF**

### 💰 **Consulta de Balance**
```bash
# Balance crítico para operaciones ATM
GET /atm/accounts/{accountId}/balance

# Respuesta mínima y crítica:
{
  "accountNumber": "124",
  "balance": 15000.00,
  "availableBalance": 14750.00,
  "currency": "USD"
}
```

### 🔐 **Validación de PIN**
```bash
# Validar PIN para operaciones
POST /atm/accounts/{accountId}/validate-pin
Content-Type: application/json

{
  "pin": "1234"
}

# Respuesta:
{
  "valid": true,
  "accountStatus": "ACTIVE"
}
```

### 💸 **Retiro de Efectivo**
```bash
# Ejecutar retiro ATM
POST /atm/accounts/{accountId}/withdraw
Content-Type: application/json

{
  "amount": 500.00,
  "pin": "1234"
}

# Respuesta:
{
  "success": true,
  "transactionId": "ATM-2024-0915-001",
  "newBalance": 14500.00,
  "dispensedAmount": 500.00
}
```

### 📝 **Depósito en Efectivo**
```bash
# Ejecutar depósito ATM
POST /atm/accounts/{accountId}/deposit
Content-Type: application/json

{
  "amount": 1000.00,
  "envelopeId": "ENV-001"
}

# Respuesta:
{
  "success": true,
  "transactionId": "ATM-DEP-2024-0915-002",
  "newBalance": 15500.00,
  "depositedAmount": 1000.00
}
```

### 📄 **Recibo de Transacción**
```bash
# Generar recibo ATM
GET /atm/accounts/{accountId}/receipt/{transactionId}

# Respuesta simplificada para impresión:
{
  "transactionId": "ATM-2024-0915-001",
  "date": "2024-09-15T14:30:00Z",
  "type": "WITHDRAWAL",
  "amount": 500.00,
  "balance": 14500.00,
  "atmId": "ATM-001"
}
```

## 🧪 **Ejemplos de Uso**

### 1. Sesión Completa ATM
```bash
# Simular sesión completa de cajero automático
TOKEN=$(curl -s -X POST http://localhost:8084/auth/token \
  -H "Content-Type: application/json" \
  -d '{"username":"atm","password":"atm123"}' | jq -r '.token')

echo "=== SESIÓN ATM COMPLETA ==="

# 1. Verificar balance inicial
echo "Balance inicial:"
curl -s -H "Authorization: Bearer $TOKEN" \
  http://localhost:8083/atm/accounts/124/balance | jq '.'

# 2. Validar PIN
echo "Validando PIN:"
curl -s -X POST -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  http://localhost:8083/atm/accounts/124/validate-pin \
  -d '{"pin":"1234"}' | jq '.'

# 3. Ejecutar retiro
echo "Ejecutando retiro de $500:"
curl -s -X POST -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  http://localhost:8083/atm/accounts/124/withdraw \
  -d '{"amount":500.00,"pin":"1234"}' | jq '.'

# 4. Verificar balance final
echo "Balance final:"
curl -s -H "Authorization: Bearer $TOKEN" \
  http://localhost:8083/atm/accounts/124/balance | jq '.'
```

### 2. Verificación End-to-End ATM
```bash
# Script completo de verificación
echo "=== VERIFICACIÓN ATM BFF ==="

# 1. Obtener token ATM
TOKEN=$(curl -s -X POST http://localhost:8084/auth/token \
  -H "Content-Type: application/json" \
  -d '{"username":"atm","password":"atm123"}' | jq -r '.token')

echo "Token ATM obtenido: ${TOKEN:0:50}..."

# 2. Verificar balance crítico
echo "Balance de cuenta 124:"
curl -s -H "Authorization: Bearer $TOKEN" \
  http://localhost:8083/atm/accounts/124/balance | jq '.'

# 3. Verificar validación PIN
echo "Validación PIN:"
curl -s -X POST -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  http://localhost:8083/atm/accounts/124/validate-pin \
  -d '{"pin":"1234"}' | jq '.'

# 4. Verificar operación de retiro
echo "Operación de retiro (simulada):"
curl -s -X POST -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  http://localhost:8083/atm/accounts/124/withdraw \
  -d '{"amount":100.00,"pin":"1234"}' | jq '.'
```

## 🏗️ **Arquitectura Técnica**

### Stack Tecnológico
- **Spring Boot 3.3.2** - Framework principal
- **Spring WebFlux** - Cliente HTTP de alta performance
- **Spring Security** - Gestión de autenticación JWT reforzada
- **Resilience4j** - Circuit breaker crítico para ATM

### Estructura del Proyecto
```
atm-bff/
├── src/main/java/cl/duoc/atm/
│   ├── AtmBffApplication.java
│   ├── controller/
│   │   └── AtmAccountController.java       # Endpoints /atm/*
│   ├── service/
│   │   ├── AtmAccountService.java          # Lógica crítica ATM
│   │   ├── AtmSecurityService.java         # Seguridad ATM
│   │   └── JwtAuthService.java             # Gestión de tokens
│   └── config/
│       └── AtmWebClientConfig.java         # Cliente HTTP crítico
├── src/main/resources/
│   ├── application.yml                     # Config puerto 8083
│   └── atm_config.json                     # Config ATM específica
└── pom.xml                                 # Dependencias Maven
```

### Optimizaciones ATM
- ✅ **Respuestas mínimas**: Solo datos críticos
- ✅ **Velocidad máxima**: < 100ms response time
- ✅ **Transacciones atómicas**: Rollback automático en errores
- ✅ **Logging crítico**: Auditoría completa de operaciones
- ✅ **Rate limiting**: Protección contra abuso ATM

## ⚡ **Performance ATM**

### Benchmarks Críticos
- **Response Time**: < 100ms para consultas de balance
- **Transaction Time**: < 500ms para retiros/depósitos
- **Uptime**: 99.9% disponibilidad requerida
- **Concurrent Sessions**: Soporte para múltiples ATM simultáneos

### Características Críticas
- ✅ **Atomic Transactions**: Garantía de integridad
- ✅ **PIN Security**: Validación reforzada
- ✅ **Audit Trail**: Logging completo de operaciones
- ✅ **Failover**: Respaldo automático en fallos

## 🚨 **Troubleshooting**

### Error: Operación Rechazada
```bash
# Verificar estado de cuenta
curl -H "Authorization: Bearer $TOKEN" \
  http://localhost:8083/atm/accounts/124/balance

# Verificar límites de retiro
curl -H "Authorization: Bearer $TOKEN" \
  http://localhost:8083/atm/accounts/124/limits
```

### Error: PIN Inválido
```bash
# Intentos restantes de PIN
curl -H "Authorization: Bearer $TOKEN" \
  http://localhost:8083/atm/accounts/124/pin-attempts
```

### Debug ATM
```bash
# Habilitar debug para troubleshooting ATM
curl -H "Authorization: Bearer $TOKEN" \
  "http://localhost:8083/atm/accounts/124/balance?debug=true"
```

## 🔍 **Monitoreo ATM**

### Health Check Crítico
```bash
curl http://localhost:8083/actuator/health
```

### Métricas ATM
```bash
# Transacciones por minuto
curl http://localhost:8083/actuator/metrics/atm.transactions.per.minute

# Tasa de éxito de operaciones
curl http://localhost:8083/actuator/metrics/atm.success.rate

# Tiempo promedio de respuesta
curl http://localhost:8083/actuator/metrics/atm.response.time.avg
```

## 🛡️ **Seguridad ATM**

### Validaciones Implementadas
- ✅ **PIN Verification**: Validación de PIN de 4-6 dígitos
- ✅ **Amount Limits**: Límites de retiro por transacción/día
- ✅ **Account Status**: Verificación de estado de cuenta activo
- ✅ **Transaction Limits**: Control de número de transacciones por hora
- ✅ **Fraud Detection**: Detección básica de patrones fraudulentos

### Auditoría
- ✅ **Transaction Logging**: Registro completo de todas las operaciones
- ✅ **Security Events**: Logging de eventos de seguridad
- ✅ **Failed Attempts**: Registro de intentos fallidos
- ✅ **Balance Changes**: Auditoría de cambios de balance

## 🎯 **Rol en Arquitectura BFF**

```
Usuario ATM ──► ATM BFF ──► Backend_03
                  │
                  └──► Datos críticos + Operaciones seguras
```

**Responsabilidades**:
- ✅ **Adaptación de datos** para operaciones ATM críticas
- ✅ **Seguridad reforzada** para transacciones financieras
- ✅ **Performance crítica** para UX ATM
- ✅ **Auditoría completa** de operaciones sensibles

---

**🚀 ATM BFF operativo y optimizado para operaciones de cajero automático seguras y eficientes**

