# Sops 🐾

Sops es una aplicación para organizar el cuidado de las mascotas. Reúne sus datos, vacunas, visitas veterinarias y alimentación en un solo lugar.

Este proyecto fue desarrollado por **Génesis Solange Sánchez Paredes**, para el curso **Desarrollo de Aplicaciones Móviles**, a cargo del docente **Ing. Omar Sulca Correa**, en la Universidad de Huánuco.

Este repositorio reúne el proyecto, las capturas de sus pantallas y la bitácora del desarrollo.

## Funciones desarrolladas

- Ver el total de mascotas registradas en Inicio.
- Ver la lista de mascotas y abrir la ficha de cada una.
- Registrar y guardar una mascota en el celular.
- Elegir, cambiar o quitar su foto desde el formulario y verla en su ficha.
- Editar sus datos o eliminar su ficha con confirmación.
- Guardar vacunas y consultar las que pertenecen a cada mascota.
- Abrir el detalle de una vacuna para ver sus fechas, veterinario y observaciones.
- Editar los datos de una vacuna guardada.
- Eliminar una vacuna con confirmación.
- Guardar visitas veterinarias y consultarlas en el historial de cada mascota.
- Consultar vacunas, visitas y medicamentos en un historial ordenado por fecha.
- Guardar el historial en PDF o compartirlo con otra aplicación.
- Tocar una visita del historial para abrir su detalle.
- Editar una visita guardada desde su detalle.
- Eliminar una visita con confirmación.
- Guardar la alimentación y consultar los registros de cada mascota.
- Tocar un registro de alimentación para ver su detalle.
- Editar la alimentación guardada o eliminarla con confirmación.
- Leer consejos de cuidado para perros y gatos.

## Funcionamiento

Desde **Inicio → icono de la huella** se puede seleccionar una mascota y consultar su ficha. Allí se encuentran los accesos a vacunas, historial médico y alimentación. Cada sección cuenta con un botón para abrir su formulario.

En la ficha de una mascota guardada, **editar mascota** abre el formulario con sus datos. **Eliminar mascota** pide confirmar antes de borrar el registro y regresar a la lista.

La huella de la barra abre la lista de mascotas y el signo **+** abre su registro. En los tres puntos están Inicio, Consejos y Acerca de Sops. La flecha y el botón Atrás permiten regresar a la pantalla anterior.

En la lista de vacunas, al tocar una tarjeta se abre su detalle con los datos guardados y la mascota a la que pertenece. El botón **editar vacuna** abre el formulario con sus datos actuales; al guardar los cambios, el detalle y la lista se actualizan.

En ese mismo detalle, **eliminar vacuna** permite borrar el registro después de confirmar. Al cancelar, la vacuna se conserva; al eliminarla, se regresa a la lista actualizada.

Los formularios indican si falta completar un campo obligatorio. Al guardar una mascota se abre su ficha; al guardar una vacuna se regresa a su lista. Al guardar una visita se regresa al historial actualizado de la mascota. Al guardar la alimentación también se regresa a la lista actualizada.

Al tocar una visita del historial se abre su detalle, con el diagnóstico, tratamiento, veterinario y próxima revisión. Los campos que no tienen datos muestran «sin registrar». El botón **editar visita** abre el formulario con los datos actuales y guarda los cambios en la misma visita. **Eliminar visita** pide confirmar antes de borrar y regresar al historial actualizado.

## Estado del proyecto

El registro de mascotas ya guarda los datos en el celular y abre su ficha. Mis mascotas muestra los registros guardados y se actualiza al volver a la pantalla. También permite editar y eliminar mascotas. Las vacunas se guardan vinculadas a la mascota seleccionada y aparecen en su lista. Las visitas también se guardan por mascota y se muestran en su historial. La alimentación se guarda por mascota, con el tipo de alimento, cantidad, horarios, veces al día y observaciones. Los recordatorios activos programan avisos en el celular, si las notificaciones están permitidas.

## Antes y ahora

### Primera versión

Se crearon las pantallas, el menú y los formularios. La lista mostraba cinco mascotas de ejemplo y permitía abrir sus fichas. Al completar un formulario se mostraba un resumen, pero los datos no se guardaban.

### Avances con Room

Primero se preparó la base de datos de mascotas. Después se conectó el formulario para guardar los registros y abrir su ficha. Luego se conectó Mis mascotas para consultar los datos guardados. El siguiente avance agregó la edición y eliminación desde la ficha.

| Parte de la app | Antes | Ahora |
| --- | --- | --- |
| Historial médico | Mostraba las visitas guardadas. | Reúne vacunas, visitas y medicamentos de la mascota, del más reciente al más antiguo. |
| Exportación | No se podía guardar el historial en un documento. | Permite elegir dónde guardar el PDF y compartirlo desde Android. |
| Inicio | Mostraba una presentación general de la app. | Muestra el total de mascotas guardadas y lo actualiza al regresar. |
| Registro de mascotas | Mostraba una ficha sin guardar los datos. | Guarda la mascota en el celular y abre su ficha. |
| Mis mascotas | Mostraba las cinco mascotas de ejemplo. | Muestra las mascotas guardadas y se actualiza al regresar. |
| Editar mascota | No había una opción para cambiar sus datos. | Abre el formulario con los datos actuales y guarda los cambios en el mismo registro. |
| Eliminar mascota | No se podían borrar mascotas desde la ficha. | Pide confirmación, elimina el registro y actualiza la lista. |
| Al cerrar la app | Los datos ingresados se perdían. | Las mascotas registradas permanecen guardadas. |
| Vacunas | Mostraba registros de ejemplo y el formulario solo mostraba un resumen. | Guarda las vacunas de la mascota seleccionada y actualiza su lista. |
| Detalle de vacuna | Solo se podían ver los datos resumidos de la tarjeta. | Al tocarla se abre una pantalla con sus datos completos. |
| Editar vacuna | No se podían cambiar los datos de una vacuna guardada. | El formulario carga sus datos y actualiza el mismo registro. |
| Eliminar vacuna | No había una opción para borrar una vacuna. | Pide confirmación y elimina solo la vacuna seleccionada. |
| Visitas veterinarias | El formulario mostraba un resumen sin guardar. | Guarda la visita y actualiza el historial de la mascota. |
| Detalle de visita | Los datos se consultaban en la tarjeta del historial. | Al tocar la tarjeta se abre una pantalla con todos sus datos guardados. |
| Editar visita | No se podían modificar las visitas guardadas. | Carga los datos en el formulario y actualiza la misma visita. |
| Eliminar visita | No se podían borrar visitas desde su detalle. | Pide confirmación y actualiza el historial al eliminar la visita. |
| Alimentación | El formulario mostraba un resumen sin guardar. | Guarda los registros por mascota y actualiza su lista al regresar. |
| Detalle de alimentación | Los datos aparecían en las tarjetas de la lista. | Al tocar una tarjeta se abre el detalle del registro guardado. |
| Editar alimentación | No se podían cambiar los registros guardados. | Carga los datos en el formulario y actualiza el mismo registro. |
| Eliminar alimentación | No se podían borrar registros desde su detalle. | Pide confirmación y regresa a la lista actualizada. |

Esta sección se irá ampliando con los siguientes avances.

En vacunas primero se prepararon la entidad, su DAO y la tabla en la base de datos. Después se agregó la relación con las mascotas y se conectaron el formulario y la lista. Cada mascota muestra sus propias vacunas. Al eliminar una mascota también se eliminan sus vacunas, previa confirmación.

El siguiente avance agregó la pantalla de detalle para consultar toda la información de una vacuna desde su tarjeta.

Después se agregó la edición de vacunas, reutilizando el formulario y conservando la mascota a la que pertenece cada registro.

Más adelante se añadió la eliminación con confirmación desde el detalle, actualizando la lista de la mascota al terminar.

## Cómo abrir el proyecto

Se desarrolló con **Android Studio Quail 3 | 2026.1.3**.

1. Descargar el proyecto y abrir su carpeta en Android Studio.
2. Esperar a que termine de cargar e instalar los componentes que solicite.
3. Seleccionar un emulador o conectar un celular con Android 7.0 o una versión posterior.
4. Pulsar el botón **▶** para ejecutar la aplicación.

## Avances del proyecto

La [bitácora](BITACORA.md) reúne los avances y las dificultades encontradas durante el desarrollo. Las [capturas](evidencias/capturas/) muestran las pantallas de la aplicación.

## Pantallas

Estas capturas corresponden a la primera versión de Sops. Se conservan para mostrar cómo empezó el proyecto; las capturas de los nuevos avances se agregarán por separado.

### Primera versión

| Inicio | Mis mascotas | Ficha de mascota |
| --- | --- | --- |
| <img src="evidencias/capturas/01_inicio.png" width="220" alt="Inicio de Sops"> | <img src="evidencias/capturas/02_lista_mascotas.png" width="220" alt="Lista con las cinco mascotas"> | <img src="evidencias/capturas/03_detalle_mascota.png" width="220" alt="Ficha de Firulais"> |

| Registrar mascota | Vacunas | Registrar vacuna |
| --- | --- | --- |
| <img src="evidencias/capturas/04_registro_mascota.png" width="220" alt="Formulario de mascota"> | <img src="evidencias/capturas/05_vacunas.png" width="220" alt="Lista de vacunas"> | <img src="evidencias/capturas/06_registro_vacuna.png" width="220" alt="Formulario de vacuna"> |

| Historial médico | Registrar visita | Alimentación |
| --- | --- | --- |
| <img src="evidencias/capturas/07_historial_medico.png" width="220" alt="Historial médico de Firulais"> | <img src="evidencias/capturas/08_registro_visita.png" width="220" alt="Formulario de visita veterinaria"> | <img src="evidencias/capturas/09_alimentacion.png" width="220" alt="Datos de alimentación"> |

| Registrar alimentación | Consejos | Acerca de Sops |
| --- | --- | --- |
| <img src="evidencias/capturas/10_registro_alimentacion.png" width="220" alt="Formulario de alimentación"> | <img src="evidencias/capturas/11_consejos.png" width="220" alt="Consejos para perros y gatos"> | <img src="evidencias/capturas/12_acerca_de_sops.png" width="220" alt="Acerca de Sops"> |

### Menú

<img src="evidencias/capturas/13_menu.png" width="260" alt="Menú de opciones desplegado">

### Continuación de las pantallas

| Registro de mascota | Registro de vacuna | Acerca de Sops |
| --- | --- | --- |
| <img src="evidencias/capturas/04b_registro_mascota_continuacion.png" width="220" alt="Parte inferior del registro de mascota"> | <img src="evidencias/capturas/06b_registro_vacuna_continuacion.png" width="220" alt="Parte inferior del registro de vacuna"> | <img src="evidencias/capturas/12b_acerca_de_sops_continuacion.png" width="220" alt="Autora y versión de Sops"> |


### Hito 2: mascotas y vacunas guardadas

Estas capturas muestran el registro, la consulta, la edición y la eliminación de mascotas y vacunas. Los formularios contienen los datos ingresados durante el recorrido.

| Registrar mascota | Ficha guardada | Editar mascota |
| --- | --- | --- |
| <img src="evidencias/capturas/hito2/03_registro_mascota.png" width="220" alt="Registrar mascota"> | <img src="evidencias/capturas/hito2/04_detalle_mascota.png" width="220" alt="Ficha guardada"> | <img src="evidencias/capturas/hito2/06_editar_mascota.png" width="220" alt="Editar mascota"> |

| Registrar vacuna | Vacunas de la mascota | Detalle de vacuna |
| --- | --- | --- |
| <img src="evidencias/capturas/hito2/08_registro_vacuna.png" width="220" alt="Registrar vacuna"> | <img src="evidencias/capturas/hito2/09_lista_vacunas.png" width="220" alt="Vacunas de la mascota"> | <img src="evidencias/capturas/hito2/10_detalle_vacuna.png" width="220" alt="Detalle de vacuna"> |

| Editar vacuna | Vacuna actualizada | Confirmar eliminación |
| --- | --- | --- |
| <img src="evidencias/capturas/hito2/11_editar_vacuna.png" width="220" alt="Editar vacuna"> | <img src="evidencias/capturas/hito2/12_vacuna_actualizada.png" width="220" alt="Vacuna actualizada"> | <img src="evidencias/capturas/hito2/13_eliminar_vacuna.png" width="220" alt="Confirmar eliminación"> |

| Lista después de eliminar | Eliminar mascota | Consejos |
| --- | --- | --- |
| <img src="evidencias/capturas/hito2/14_lista_vacunas_actualizada.png" width="220" alt="Lista después de eliminar"> | <img src="evidencias/capturas/hito2/15_eliminar_mascota.png" width="220" alt="Eliminar mascota"> | <img src="evidencias/capturas/hito2/17_consejos.png" width="220" alt="Consejos"> |

El resto de las imágenes está en la [carpeta de capturas del Hito 2](evidencias/capturas/hito2/). El video del recorrido incluye la escritura de los formularios y una breve explicación en pantalla de la organización del código. Se adjunta por separado en Classroom.

Desde el detalle de alimentación se puede editar el registro usando el mismo formulario. Al eliminar, se pide confirmación y se regresa a la lista actualizada.


El panel de Inicio muestra el total de mascotas, las vacunas programadas y las próximas revisiones. Los cuidados se ordenan por fecha e indican si están vencidos, corresponden a hoy o son próximos. Las fechas que no se pueden interpretar aparecen para revisión. Tocar el cuidado abre su detalle y tocar el nombre abre la ficha de la mascota. El panel se actualiza al regresar y muestra un mensaje cuando no hay registros programados.

La foto de la mascota es opcional. Se elige con el selector de archivos del celular y se conserva al guardar. Si se quita la foto o el archivo deja de estar disponible, se muestra la huella de Sops.

Desde la ficha de cada mascota se abre Medicamentos. El formulario guarda nombre, dosis, intervalo en horas, fechas de inicio y fin e indicaciones. La lista se actualiza al regresar y muestra solo los medicamentos de esa mascota. Al tocar una tarjeta se abre su detalle con la mascota, dosis, intervalo, fechas, indicaciones y estado. Desde el detalle también se puede editar el mismo registro o eliminarlo con confirmación. Los avisos se configuran desde Recordatorios.

En **Historial médico**, cada tarjeta abre el detalle de su registro. **Guardar PDF** permite elegir la carpeta y el nombre del archivo; **Compartir PDF** abre las aplicaciones disponibles. El documento contiene los datos de la mascota y su historial, y agrega páginas cuando hace falta.

Se preparó la base de los recordatorios, con título, descripción, fecha y hora para cada mascota. Desde la ficha de cada mascota se puede abrir Recordatorios, agregar un título, una descripción opcional y elegir fecha y hora. Los registros se guardan en el celular y aparecen ordenados por fecha. Al tocar una tarjeta se puede editar el mismo recordatorio o eliminarlo con confirmación. El formulario permite activarlo o desactivarlo; para dejarlo activo, la fecha y hora deben ser futuras. Los avisos se configuran desde Recordatorios.


### Avisos de recordatorios

En Recordatorios, **Activar avisos** permite habilitar las notificaciones. Al guardar un recordatorio activo se programa su aviso; al editarlo se actualiza y al desactivarlo o eliminarlo se cancela. Tocar una notificación abre los recordatorios de su mascota. También se recuperan los avisos futuros después de reiniciar el celular.

La hora de entrega puede variar por el ahorro de batería del celular. Se comprobó en el emulador la entrega de un aviso, su cancelación y que los registros inactivos o eliminados no generen notificaciones.


Se preparó la tabla de salud para guardar alergias, enfermedades, antecedentes y observaciones. Cada mascota tendrá una sola ficha de salud. Desde la ficha de la mascota, **Datos de salud** abre sus alergias, enfermedades, antecedentes y observaciones. Se puede completar o modificar la misma ficha y guardar los cambios. Basta con completar uno de los campos.


### Datos de salud

Desde la ficha de cada mascota, **Datos de salud** permite consultar, guardar y modificar alergias, enfermedades, antecedentes y observaciones. Cada mascota conserva su propia informacion. El boton **Eliminar datos de salud** pide confirmacion y borra esa informacion, conservando la mascota y sus demas registros.

La ficha de salud tambien aparece al guardar o compartir el historial en PDF. Se comprobo en el emulador el registro, la consulta, la edicion, la validacion del formulario vacio y la eliminacion con sus opciones de cancelar y confirmar.


### Registro de usuarios

Desde **Iniciar sesion**, **Crear cuenta** abre el registro de nombre, correo y contrasena. Las cuentas se guardan en el celular con Room. El formulario revisa el correo, pide una contrasena de al menos 8 caracteres y comprueba su confirmacion. No permite repetir un correo aunque se escriba con mayusculas. La contrasena se guarda transformada, no como fue escrita.

Se comprobo el registro y las validaciones en el emulador. El inicio de sesion permite acceder a las mascotas de cada cuenta.


### Inicio y cierre de sesion

Para ingresar se usa el correo y la contrasena de una cuenta registrada en el mismo celular. La sesion se conserva al cerrar y volver a abrir la app. Cada cuenta tiene su propia lista de mascotas, resumen de inicio y registros de cuidado. Las mascotas nuevas quedan vinculadas a la cuenta que las registra.

Si hay mascotas guardadas antes de crear las cuentas, la app pregunta si se desean vincular a la cuenta que ingresa. Al hacerlo se conservan sus vacunas, visitas, medicamentos, alimentacion y datos de salud. Si se elige **Ahora no**, se mantienen guardadas para vincularlas en otro ingreso.

En los tres puntos, **Cerrar sesion** pide confirmacion y regresa al acceso. Para cambiar de cuenta, se cierra la sesion y se ingresa con el otro correo. Los avisos muestran solo recordatorios de la cuenta abierta.


## Documentación de la entrega final

El [informe de desarrollo y pruebas](documentacion/INFORME_DESARROLLO_Y_PRUEBAS.docx) incluye el plan final, las etapas del desarrollo, las pruebas y 15 capturas actuales. Los [scripts de la base de datos](base_de_datos/) corresponden a Room versión 11 y contienen datos de prueba. Las [evidencias de comprobación](evidencias/pruebas/) registran los resultados y la revisión de GitHub. El video queda para una etapa posterior.
