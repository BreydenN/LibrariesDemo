# 🧪 Demo de Librerías Android – C-Alerts & C-ViewToShimmerEffect

Este proyecto demuestra el uso práctico de dos librerías Android creadas por mí:

- 🚨 **[C-Alerts](https://github.com/BreydenN/C-Alerts)**: Diálogos reutilizables para loading, éxito y error.
- 💫 **[C-ViewToShimmerEffect](https://github.com/BreydenN/C-ViewToShimmerEffect)**: Layouts de carga tipo *shimmer* para listados.

Ideal para ver **cómo integrarlas en un proyecto real** con ViewBinding, RecyclerView, y simulación de carga de datos.

---

## 📱 Funcionalidades incluidas

### ✅ C-Alerts en acción
- Botones para mostrar/cerrar diálogos de **loading**, **éxito** y **error**.
- Simulación de operación asíncrona: loading → espera 4s → cierre automático.

### 💫 C-ViewToShimmerEffect en acción
- Lista de productos con **shimmer de carga** al iniciar.
- Datos simulados localmente (sin API externa).
- Transición suave: shimmer → RecyclerView con `DiffUtil`.

---

## 🛠️ Cómo ejecutar el proyecto

1. Clona el repositorio:
   ```bash
   git clone https://github.com/BreydenN/C-Libraries-Demo.git
   ```
2. Ábrelo en Android Studio (se requiere AGP 8.0+ y Kotlin DSL).
3. Ejecuta la app y prueba las dos pantallas:
   * Shimmer Demo
   * Alert Dialogs Demo

