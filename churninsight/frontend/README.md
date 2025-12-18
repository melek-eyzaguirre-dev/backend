# 🎨 ChurnInsight Frontend - Next.js 14

Frontend moderno construido con Next.js 14 y Shadcn/ui para la predicción de customer churn.

## 🚀 Inicio Rápido

### Requisitos
- Node.js 18+
- npm o yarn

### Instalación

```bash
# 1. Instalar dependencias
npm install

# 2. Ejecutar en desarrollo
npm run dev

# 3. Build para producción
npm run build
npm start
```

La aplicación estará disponible en `http://localhost:3000`

## 📚 Estructura del Proyecto

```
frontend/
├── src/
│   ├── app/
│   │   ├── layout.tsx          # Layout global
│   │   ├── page.tsx            # Home
│   │   └── globals.css         # Estilos globales
│   ├── components/             # Componentes reutilizables
│   ├── lib/                    # Utilitarios
│   └── services/               # Consumo de APIs
├── public/                     # Archivos estáticos
├── package.json
├── next.config.js
├── tailwind.config.js
├── tsconfig.json
└── README.md
```

## 🎯 Funcionalidades Principales

- ✅ Interfaz moderna y responsive
- ✅ Predicción individual de churn
- ✅ Dashboard con métricas
- ✅ Visualizaciones interactivas
- ✅ Modo oscuro
- ✅ Optimización para SEO

## 🔧 Configuración

### Variables de Entorno

Crear archivo `.env.local`:
```env
NEXT_PUBLIC_API_URL=http://localhost:8080/api
NEXT_PUBLIC_ML_URL=http://localhost:8000/api
```

## 📦 Dependencias Principales

| Paquete | Propósito |
|---------|----------|
| next | Framework React |
| react | Librería UI |
| typescript | Tipado estático |
| tailwindcss | Estilos utility-first |
| shadcn/ui | Componentes accesibles |

## 🧪 Testing

```bash
# Tests unitarios (configurar jest)
npm run test

# E2E testing (configurar playwright)
npm run test:e2e
```

## 🐳 Docker

```bash
# Construir imagen
docker build -t churninsight-frontend:latest .

# Ejecutar contenedor
docker run -p 3000:3000 churninsight-frontend:latest
```

## 📱 Responsive Design

- ✅ Mobile first approach
- ✅ Breakpoints: xs, sm, md, lg, xl, 2xl
- ✅ Pruebas en múltiples dispositivos

## ⚡ Performance

- ✅ Image optimization
- ✅ Code splitting automático
- ✅ Lazy loading de componentes
- ✅ CSS-in-JS optimizado

## 🔗 Integración con APIs

### Backend (Spring Boot)
```typescript
// Consumir API del backend
const response = await fetch(
  `${process.env.NEXT_PUBLIC_API_URL}/customers`
);
```

### ML Service (FastAPI)
```typescript
// Obtener predicción
const response = await fetch(
  `${process.env.NEXT_PUBLIC_ML_URL}/predict`,
  {
    method: 'POST',
    body: JSON.stringify(customerData)
  }
);
```

## 🚀 Deploy

### Vercel (Recomendado)
```bash
npm install -g vercel
vercel
```

### OCI Free Tier
```bash
# Construir
npm run build

# Deploy con Docker
docker build -t churninsight-frontend:latest .
# Push a OCI Container Registry
```

## 🐛 Troubleshooting

**Error de puerto 3000:**
```bash
npm run dev -- -p 3001
```

**Limpieza de caché:**
```bash
rm -rf .next
npm run dev
```

---

Para más información, ver [documentación principal](../docs/ARQUITECTURA_TECNICA.md)
