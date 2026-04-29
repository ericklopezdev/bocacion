# 🍽️ Bocación — App de Cafetería Universitaria

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![Material Design](https://img.shields.io/badge/Material%20Design-757575?style=for-the-badge&logo=material-design&logoColor=white)

**Bocación** es una aplicación móvil Android para la gestión integral de la cafetería universitaria. Permite a los estudiantes consultar el menú, realizar pedidos y pagar desde su celular, mientras que los empleados gestionan los pedidos en tiempo real y el administrador supervisa reportes, productos y usuarios.

---

## Funcionalidades principales

### Estudiante
- Explorar el menú del día (platos y snacks)
- Agregar productos al carrito y realizar el pedido
- Seguimiento del estado del pedido en tiempo real
- Historial de pedidos anteriores
- Calificar y dejar reseñas de productos
- Gestión de perfil

### Empleado
- Ver y atender pedidos pendientes
- Actualizar el estado de cada pedido
- Consultar historial de pedidos atendidos

### Administrador
- Gestión de productos (altas, bajas, modificaciones)
- Gestión de usuarios (estudiantes y empleados)
- Reportes de ventas y estadísticas
- Comparativas de consumo
- Monitoreo del flujo de personas

---

## Tecnologías utilizadas

| Capa | Tecnología |
|---|---|
| Lenguaje | Java 11 |
| Plataforma | Android (minSdk 24 / targetSdk 36) |
| Autenticación | Firebase Authentication |
| Base de datos | Firebase Firestore + Realtime Database |
| Almacenamiento | Firebase Storage |
| Notificaciones push | Firebase Cloud Messaging (FCM) |
| UI | Material Design 3 / AndroidX |
| Build | Gradle (Kotlin DSL) |

---

## Arquitectura

El proyecto sigue una arquitectura en capas:

```
com.capstone.bocacion
├── data
│   ├── firebase/       # Managers de Firebase (Auth, Firestore, Storage, RTDB)
│   ├── model/          # Modelos de datos (Producto, Pedido, Usuario, …)
│   └── repository/     # Repositorios por dominio
├── ui
│   ├── auth/           # Login, registro, recuperación de contraseña
│   ├── estudiante/     # Vistas del rol estudiante
│   ├── empleado/       # Vistas del rol empleado
│   ├── admin/          # Panel de administración
│   └── components/     # Adapters y componentes reutilizables
├── services/           # Lógica de negocio (pagos, stock, notificaciones, flujo)
├── notifications/      # Servicio FCM y helpers de notificación
└── utils/              # Constantes, validadores, sesión, red
```

---

## Roles de usuario

```
┌──────────────┐     ┌──────────────┐     ┌──────────────────┐
│  Estudiante  │     │   Empleado   │     │  Administrador   │
│              │     │              │     │                  │
│ · Ver menú   │     │ · Pedidos    │     │ · Productos      │
│ · Carrito    │     │   pendientes │     │ · Usuarios       │
│ · Pagar      │     │ · Historial  │     │ · Reportes       │
│ · Calificar  │     │              │     │ · Comparativas   │
└──────────────┘     └──────────────┘     └──────────────────┘
```

---

## Requisitos previos

- Android Studio Meerkat o superior
- JDK 11
- Cuenta de Firebase con proyecto configurado
- Archivo `google-services.json` en `app/`

---

## Instalación y ejecución

1. Clona el repositorio:
   ```bash
   git clone https://github.com/tu-usuario/bocacion.git
   ```
2. Abre el proyecto en Android Studio.
3. Asegúrate de que el archivo `google-services.json` esté en la carpeta `app/`.
4. Sincroniza Gradle y ejecuta en un emulador o dispositivo físico (Android 7.0+).

---

## Estructura de la base de datos (Firestore)

Colecciones principales:

- `usuarios` — estudiantes, empleados y administradores
- `productos` — platos y snacks con precio, stock e imagen
- `pedidos` — pedidos con estado, detalle y referencias al usuario
- `calificaciones` — reseñas de productos por usuario
- `notificaciones` — notificaciones por destinatario

---

## Capturas de pantalla

| | | |
|:---:|:---:|:---:|
| ![Pantalla 1](assets/one.jpeg) | ![Pantalla 2](assets/two.jpeg) | ![Pantalla 3](assets/three.jpeg) |

