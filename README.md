# 🎓 Santísimo Cristo de la Sala APP

<p align="center">
  <img src="https://img.shields.io/badge/Android-Application-2A9D8F?style=for-the-badge&logo=android&logoColor=white" />
  <img src="https://img.shields.io/badge/Kotlin-Language-243B53?style=for-the-badge&logo=kotlin&logoColor=white" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-UI-52796F?style=for-the-badge&logo=jetpackcompose&logoColor=white" />
  <img src="https://img.shields.io/badge/Estado-En%20desarrollo-E9C46A?style=for-the-badge" />
</p>

<p align="center">
  <b>Una aplicación Android diseñada para facilitar la gestión educativa y el seguimiento del alumnado.</b>
</p>

---

## 📖 Sobre el proyecto

**Santísimo Cristo de la Sala APP** es un proyecto de desarrollo Android cuyo objetivo es crear una herramienta sencilla, visual e intuitiva para apoyar la gestión del alumnado dentro del entorno escolar.

La aplicación está planteada para que el profesorado pueda gestionar información de sus alumnos, registrar puntuaciones de diferentes actividades y consultar su evolución académica.

Por otra parte, cada alumno podrá disponer de un espacio propio donde consultar su información y los resultados obtenidos.

El proyecto se encuentra actualmente en desarrollo y sus funcionalidades se irán incorporando progresivamente.

## 🎯 Objetivos principales

- 👨‍🏫 Facilitar la gestión del alumnado por parte del profesorado.
- 📝 Registrar y consultar puntuaciones de actividades.
- 📊 Mostrar la evolución y el rendimiento individual de cada alumno.
- 📸 Permitir incorporar fotografías del alumnado con las autorizaciones correspondientes.
- 🪪 Generar carnets o certificados personalizados de participación.
- 📱 Ofrecer una interfaz sencilla y adaptada a dispositivos Android.

## 🛠️ Tecnologías utilizadas

| Tecnología | Utilidad |
|---|---|
| Kotlin | Lenguaje principal de programación. |
| Jetpack Compose | Desarrollo de la interfaz gráfica. |
| Material Design 3 | Componentes y diseño visual. |
| Android Studio | Entorno de desarrollo. |
| Git y GitHub | Control de versiones. |

## 🎨 Diseño de la aplicación

La interfaz busca transmitir una imagen moderna, agradable y cercana al entorno educativo.

La propuesta visual utiliza una combinación de colores suaves para conseguir una experiencia cómoda y accesible:

| Color | Código | Uso |
|---|---|---|
| Azul oscuro | `#243B53` | Elementos principales y navegación. |
| Verde azulado | `#2A9D8F` | Acciones y elementos destacados. |
| Verde suave | `#52796F` | Elementos secundarios. |
| Fondo claro | `#F4F7F5` | Fondos y superficies. |
| Amarillo suave | `#E9C46A` | Detalles y avisos. |

## 📂 Estructura del proyecto

```text
SantisimoCristoDeLaSalaAPP/
│
└── SantisimoCristoDeLaSala/
    │
    ├── app/
    │   └── src/
    │       └── main/
    │           ├── java/
    │           │   └── com/ignacio/santisimocristodelasala/
    │           │       ├── model/
    │           │       ├── ui/
    │           │       │   ├── components/
    │           │       │   ├── scenes/
    │           │       │   └── theme/
    │           │       └── MainActivity.kt
    │           │
    │           └── res/
    │
    ├── build.gradle.kts
    ├── settings.gradle.kts
    └── gradle/
```

La organización del código separa los modelos de datos, los componentes visuales, las pantallas y el tema de la aplicación.

## 🚧 Estado del desarrollo

El proyecto se encuentra en una fase inicial de desarrollo.

- [x] Configuración inicial del proyecto Android.
- [x] Integración de Jetpack Compose.
- [x] Creación de la estructura de navegación.
- [x] Primeras pantallas de la aplicación.
- [x] Modelo inicial de datos.
- [ ] Sistema definitivo de usuarios y acceso.
- [ ] Gestión del alumnado.
- [ ] Registro de puntuaciones.
- [ ] Consulta individual de resultados.
- [ ] Almacenamiento local de información.
- [ ] Incorporación de fotografías.
- [ ] Generación automática de carnets en PDF.

*Las funcionalidades pendientes se incorporarán durante las siguientes fases del desarrollo.*

## 🔐 Privacidad y almacenamiento

La idea inicial contempla un sistema de almacenamiento local, de manera que la información pueda mantenerse en el propio dispositivo sin depender necesariamente de un servidor externo.

En caso de incorporar fotografías de menores, se tendrá en cuenta la autorización de sus padres o tutores legales y la protección de los datos personales.

## 📲 Instalación y ejecución

Para abrir el proyecto:

1. Descargar o clonar el repositorio.
2. Abrir Android Studio.
3. Seleccionar la carpeta del proyecto.
4. Esperar a que Gradle sincronice las dependencias.
5. Ejecutar la aplicación en un emulador o dispositivo Android compatible.

Clonar el repositorio:

```bash
git clone https://github.com/pequegar/SantisimoCristoDeLaSalaAPP.git
```

## 👨‍💻 Autor
Proyecto desarrollado por Ignacio Rodríguez.

Desarrollo Android utilizando Kotlin y Jetpack Compose.

<p align="center">
  <b>🎓 Santísimo Cristo de la Sala APP</b>
  <br/>
  <i>Tecnología al servicio de la educación.</i>
</p>
