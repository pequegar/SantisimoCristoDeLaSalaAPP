# 🎓 Santísimo Cristo de la Sala APP

<p align="center">
  <img src="https://img.shields.io/badge/Android-Application-2A9D8F?style=for-the-badge&logo=android&logoColor=white" />
  <img src="https://img.shields.io/badge/Kotlin-Programming-243B53?style=for-the-badge&logo=kotlin&logoColor=white" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-UI-52796F?style=for-the-badge&logo=jetpackcompose&logoColor=white" />
  <img src="https://img.shields.io/badge/Status-In%20Development-E9C46A?style=for-the-badge" />
</p>

<p align="center">
  <b>Tecnología, educación y robótica en una misma aplicación.</b>
</p>

---

## 📖 Sobre el proyecto

**Santísimo Cristo de la Sala APP** es una aplicación Android desarrollada con Kotlin y Jetpack Compose, orientada a facilitar la gestión del alumnado dentro del entorno educativo.

El proyecto nace como una herramienta complementaria para una propuesta educativa relacionada con el área de Conocimiento del Medio y la robótica.

Su finalidad es permitir que el profesorado pueda gestionar los alumnos, registrar las puntuaciones obtenidas en las actividades y consultar su información de forma sencilla.

Además, se contempla un perfil individual para cada estudiante y la posibilidad de generar carnets personalizados de participación.

Actualmente, la aplicación se encuentra en desarrollo.

## 🎯 Objetivos del proyecto

- 👨‍🏫 Facilitar la gestión del alumnado por parte del profesorado.
- 📝 Registrar puntuaciones de actividades mediante una escala de 0 a 100.
- 👤 Permitir que cada alumno consulte sus propios resultados.
- 📸 Incorporar fotografías del alumnado con la autorización correspondiente.
- 🪪 Generar carnets personalizados de participación.
- 📄 Exportar los carnets en formato PDF para su impresión o almacenamiento.
- 📱 Crear una interfaz intuitiva y adaptada a móviles y tablets Android.

## 🛠️ Tecnologías utilizadas

| Tecnología | Descripción |
|---|---|
| Kotlin | Lenguaje principal de programación. |
| Jetpack Compose | Desarrollo de interfaces gráficas. |
| Material Design 3 | Componentes y diseño visual. |
| Android Studio | Entorno de desarrollo. |
| Gradle | Gestión y construcción del proyecto. |
| Git / GitHub | Control de versiones y almacenamiento del código. |

## 🎨 Diseño e identidad visual

La aplicación utiliza una estética moderna, sencilla y adaptada al entorno educativo.

La paleta de colores está pensada para transmitir cercanía, claridad y comodidad visual.

| Color | Código | Aplicación |
|---|---|---|
| Azul oscuro | `#243B53` | Navegación y elementos principales. |
| Verde azulado | `#2A9D8F` | Botones y acciones destacadas. |
| Verde suave | `#52796F` | Elementos secundarios. |
| Fondo claro | `#F4F7F5` | Fondos y superficies. |
| Amarillo suave | `#E9C46A` | Detalles y elementos destacados. |

## 📂 Estructura del proyecto

La organización actual del proyecto sigue una estructura modular, separando los archivos de configuración, los recursos gráficos, los modelos de datos y las diferentes pantallas de la aplicación.

```text
SantisimoCristoDeLaSalaAPP/
│
├── .idea/
│
├── SantisimoCristoDeLaSala/
│   │
│   ├── .idea/
│   │
│   ├── app/
│   │   ├── src/
│   │   │   ├── androidTest/
│   │   │   ├── main/
│   │   │   │   ├── java/
│   │   │   │   │   └── com/ignacio/inciduwu/
│   │   │   │   │       ├── MainActivity.kt
│   │   │   │   │       ├── model/
│   │   │   │   │       └── ui/
│   │   │   │   │           ├── components/
│   │   │   │   │           ├── scenes/
│   │   │   │   │           └── theme/
│   │   │   │   │
│   │   │   │   └── res/
│   │   │   │
│   │   │   └── test/
│   │   │
│   │   └── build.gradle.kts
│   │
│   ├── gradle/
│   │   └── wrapper/
│   │
│   ├── build.gradle.kts
│   ├── gradle.properties
│   ├── gradlew
│   ├── gradlew.bat
│   └── settings.gradle.kts
│
└── README.md
```

## 🚧 Estado del desarrollo

El proyecto está en una fase inicial y sus funcionalidades se irán incorporando progresivamente.

- [x] Configuración inicial del proyecto Android.
- [x] Integración de Kotlin y Jetpack Compose.
- [x] Creación de la estructura inicial de pantallas.
- [x] Primeros componentes visuales.
- [x] Modelo inicial de datos.
- [ ] Sistema de acceso de usuarios.
- [ ] Gestión y listado del alumnado.
- [ ] Registro de puntuaciones.
- [ ] Consulta individual de resultados.
- [ ] Almacenamiento local de información.
- [ ] Gestión de fotografías.
- [ ] Generación automática de carnets.
- [ ] Exportación de carnets en PDF.

## 💾 Almacenamiento y privacidad

La propuesta contempla un sistema de almacenamiento local, de manera que los datos puedan mantenerse en el propio dispositivo Android sin necesidad de depender de un servidor externo.

La información del alumnado y las fotografías deberán tratarse con especial cuidado, teniendo en cuenta las autorizaciones familiares y la normativa de protección de datos aplicable.

## 📲 Instalación y ejecución

Para abrir y ejecutar el proyecto:

1. Descargar o clonar el repositorio.
2. Abrir Android Studio.
3. Seleccionar la carpeta `SantisimoCristoDeLaSala`.
4. Esperar a que Gradle sincronice las dependencias.
5. Ejecutar la aplicación en un emulador o dispositivo Android compatible.

Clonar el repositorio:

```bash
git clone https://github.com/pequegar/SantisimoCristoDeLaSalaAPP.git
```

## 👨‍💻 Desarrollo

Proyecto desarrollado como iniciativa de aprendizaje y desarrollo de aplicaciones Android.

**Tecnologías principales:** Kotlin y Jetpack Compose.

**Repositorio:** [GitHub - SantisimoCristoDeLaSalaAPP](https://github.com/pequegar/SantisimoCristoDeLaSalaAPP)

---

<p align="center">
  <b>🎓 Santísimo Cristo de la Sala APP</b>
  <br/>
  <i>Tecnología al servicio de la educación.</i>
</p>
