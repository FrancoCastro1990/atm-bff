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
curl -X POST http://localhost:8083/auth/token \
  -H "Content-Type: application/json" \
  -d '{"user":"atm","channel":"atm"}'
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
GET /atm/accounts/{accountNumber}/balance

# Respuesta mínima y crítica:
{
  "accountNumber": "124",
  "balance": 15000.00,
  "availableBalance": 14750.00,
  "currency": "USD"
}
```

### � **Historial de Transacciones**
```bash
# Transacciones de la cuenta para ATM
GET /atm/accounts/{accountNumber}/transactions

# Respuesta simplificada para ATM:
[
  {
    "date": "2024-09-15",
    "amount": -500.00,
    "type": "WITHDRAWAL",
    "description": "ATM Withdrawal"
  }
]
```

## 🧪 **Ejemplos de Uso**

### 1. Sesión Completa ATM
```bash
# Simular sesión completa de cajero automático
TOKEN=$(curl -s -X POST http://localhost:8083/auth/token \
  -H "Content-Type: application/json" \
  -d '{"user":"atm","channel":"atm"}' | jq -r '.token')

echo "=== SESIÓN ATM COMPLETA ==="

# 1. Verificar balance inicial
echo "Balance inicial:"
curl -s -H "Authorization: Bearer $TOKEN" \
  http://localhost:8083/atm/accounts/124/balance | jq '.'

# 2. Verificar transacciones recientes
echo "Transacciones recientes:"
curl -s -H "Authorization: Bearer $TOKEN" \
  http://localhost:8083/atm/accounts/124/transactions | jq '.[0]'
```

### 2. Verificación End-to-End ATM
```bash
# Script completo de verificación
echo "=== VERIFICACIÓN ATM BFF ==="

# 1. Obtener token ATM
TOKEN=$(curl -s -X POST http://localhost:8083/auth/token \
  -H "Content-Type: application/json" \
  -d '{"user":"atm","channel":"atm"}' | jq -r '.token')

echo "Token ATM obtenido: ${TOKEN:0:50}..."

# 2. Verificar balance crítico
echo "Balance de cuenta 124:"
curl -s -H "Authorization: Bearer $TOKEN" \
  http://localhost:8083/atm/accounts/124/balance | jq '.'

# 3. Verificar transacciones
echo "Transacciones de cuenta 124:"
curl -s -H "Authorization: Bearer $TOKEN" \
  http://localhost:8083/atm/accounts/124/transactions | jq '.[0]'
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
```

### Error: Token ATM Expirado
```bash
# Renovar token específicamente para ATM
curl -X POST http://localhost:8083/auth/token \
  -H "Content-Type: application/json" \
  -d '{"user":"atm","channel":"atm"}'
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
- ✅ **JWT Authentication**: Tokens específicos para canal ATM
- ✅ **Channel Validation**: Verificación de canal ATM
- ✅ **Account Validation**: Verificación de existencia de cuenta
- ✅ **Data Minimization**: Solo información crítica disponible

### Auditoría
- ✅ **Access Logging**: Registro de todos los accesos ATM
- ✅ **Balance Queries**: Auditoría de consultas de balance
- ✅ **Transaction Access**: Registro de acceso a transacciones
- ✅ **Security Events**: Logging de eventos de seguridad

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

