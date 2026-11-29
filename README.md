# Proyecto Parcelas

Aplicación para la gestión de parcelas, sensores y producciones. Desarrollada con **Java**, **Spring Boot**, **Thymeleaf** y **MariaDB**.

## Autores

* **Mohamed Khddach**
* **Hugo Cayuela Egea**

## Requisitos

Para ejecutar la aplicación correctamente en tu entorno local, asegúrate de contar con:

* **Java 25**
* **MariaDB**

## Acceso a la Aplicación

Una vez iniciada la aplicación, abre un navegador e ingresa a la siguiente dirección:

* **http://localhost:8080**

## Funcionalidades

### Parcelas

* **Listado y consulta:** Ver las parcelas registradas junto con su nombre, ubicación, superficie y tipo de cultivo.
* **Vista de detalle:** Ver la información específica de una parcela.
* **Gestión:** Crear, editar y eliminar parcelas.
* **Filtrado:** Filtrar parcelas por tipo de cultivo.
* **Ordenación:** Ordenar el listado de parcelas alfabéticamente por nombre.
* **Superficie Total:** Consultar la superficie total registrada.

### Sensores

* **Listado y detalle:** Ver todos los sensores y su información detallada.
* **Gestión (CRUD):** Añadir, editar y eliminar sensores.
* **Búsqueda:** Buscar sensores por nombre.
* **Filtrado:** Filtrar la búsqueda por tipo de sensor.
* **Registro de datos:** Almacenar nombre, modelo, tipo, unidad de medida y estado.
* **Validaciones:** Controlar que los campos *nombre* y *modelo* no estén vacíos.

### Producciones

* **Listado y ordenación:** Listar producciones ordenadas automáticamente por fecha de recolección más reciente.
* **Vista de detalle:** Consultar la información específica de una producción.
* **Gestión (CRUD):** Registrar, editar y eliminar producciones.
* **Filtrado combinado:** Filtrar registros por producto, por calidad o por ambas opciones simultáneamente.
* **Métricas dinámicas:** Consultar el número total de producciones y la suma de kilogramos de los resultados filtrados.
* **Registro de datos:** Registrar producto, cantidad en kilogramos, fecha de recolección y calidad.
* **Validaciones y valores por defecto:**
  * La cantidad debe ser un número positivo y no superar el límite de 1.000.000 kg.
  * La fecha de recolección no puede ser futura.
* **Productos**
* **Calidad**

Solo he usado la ia (hugo) para ayudarme a hacer el readme y darle formato.