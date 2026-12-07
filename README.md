# eb7737u202418405 – MineTrack Platform (Southern Copper)

RESTful API for equipment monitoring built with Java 25, Spring Boot 3.5, Spring Data JPA and MySQL.
It follows Domain-Driven Design with bounded contexts (`shared`, `inventory`, `monitoring`), CQRS and an Anti-Corruption Layer.

## Endpoints
- `POST /api/v1/equipment-records` – registers an equipment record.
- `GET  /api/v1/equipments` – lists all equipments.
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## Run
1. Start MySQL (user/password in `application.properties`). Schema `southern` is auto-created.
2. Run `Eb7737u202418405Application`.

## Author
- **Full name:** Jean Pierre Condor Sandoval
- **GitHub:** @jeanpcs
- **NRC:** 7737
- **Student code:** u202418405


La  pregunta  es  de tipo Proyecto de Software y la entrega de su respuesta  es a través de envío de 
archivo empaquetado .zip (único formato válido) con nombre eb<nrc>u<código-estudiante>.zip (por 
ejemplo,  eb7380u201621873.zip),  conteniendo  el  proyecto  de  software,  en  la  Actividad
Debe crear su proyecto de solución y evidenciar la autoría

Enunciado: 
Caso Southern Copper – Minería Inteligente. 
En la industria minera, la seguridad operativa, la eficiencia del uso de activos y la trazabilidad de datos en 
tiempo real son fundamentales para optimizar la producción y reducir costos. Con esta visión y un enfoque de 
mejora continua, Southern Copper Corporation (SCC) (https://southerncoppercorp.com/), empresa minera 
real con operaciones en Perú y México, impulsa la digitalización de su flota de equipos de carguío y acarreo 
mediante soluciones IoT y analítica avanzada.  
SCC ha lanzado al mercado interno MineTrack Pro, un sistema que integra sensores y telemetría para 
monitorear carga, estado, temperatura y modo de operación de equipos críticos (palas, cargadores y 
camiones). Como parte de su estrategia, está elaborando prototipos para su nueva línea MineTrack Elite con  algoritmos  de optimización en tiempo real.

Pregunta 1 (20 p.). 
Usted se integra al backend software developer team, a cargo de la creación de un RESTful API que brinde 
soporte a las operaciones de monitoreo de SCC. El ecosistema de MineTrack Platform requiere que el 
Assignments and Tracking cuente con Endpoints en el RESTful API para el manejo de la información de: 
EquipmentRecords, conformada por los atributos id, equipmentSerialNumber, operationMode, targetLoad, 
currentLoad, equipmentState, generatedAt. 
Equipments, conformada por los atributos id, serialNumber, siteId, preferredLoad. 
La tabla asociada a Equipments debe contener la siguiente información: 
id 
serialNumber 
siteId 
preferredLoad 
1 
TRX-793A-PE-0001 
101 
350.0 
2 
CAT-992K-MX-0045 
205 
400.0 
3 
KOM-PC4000-PE-0112 
101 
450.5 
4 
CAT-777G-MX-0301 
205 
380.0 
El valor de operationMode corresponde con un OperationMode enumeration con los posibles valores: 
Id 
Name 
0 
STAND_BY 
1 
ACTIVE 
El valor de equipmentState corresponde con un EquipmentState enumeration con los posibles valores: 
Id 
Name 
0 
OPERATING 
1 
MAINTENANCE 
Como reglas de negocio, SCC:
Establece que la información que se desea preservar de los Equipments, incluye id (Long, Primary Key, 
Autogenerado), serialNumber (String, obligatorio, formato válido definido por SCC), siteId (Long, 
obligatorio, positivo). 
 Establece que la información que se desea preservar de los Equipment Records, incluye id (Long, 
Primary Key, Autogenerado), equipmentSerialNumber (String, obligatorio, debe corresponder a un 
equipo existente), operationMode (OperationMode, obligatorio), targetLoad (Double, obligatorio, 
positivo), currentLoad (Double, obligatorio, positivo), equipmentState (EquipmentState, obligatorio), 
generatedAt (LocalDateTime, obligatorio, no nulo).  
 Los valores de carga (current y target) corresponden con valores decimales positivos expresados en 
toneladas (t). 
 Los valores para targetLoad deben estar entre 100.0 y 500.0. 
 serialNumber es un value object type que contiene un atributo String que debe almacenar valores 
válidos según el estándar interno (por ejemplo PREFIJO-MODELO-PAÍS-NÚMERO). 
 Requiere que la información de Equipments sea poblada en la base de datos de forma automática 
asociada al ApplicationReadyEvent event. 
 Requiere que el valor de generatedAt no sea mayor que la fecha actual. 
 Al momento del request, debe soportar que se proporcione valor para generatedAt como un String 
con la estructura “yyyy-MM-dd HH:mm:ss”. 
 Al momento del request, los valores para operationMode y equipmentState se proporcionan como 
String. 
 Especifica que al momento de registrar un equipmentRecord, asumiendo datos válidos, debe 
confirmarse que el valor de equipmentSerialNumber corresponda con un equipment existente. De 
Página 4 de 7 
ser esto cierto, luego de realizar el registro, se debe emitir un EquipmentRecordRegisteredEvent 
integration event_, conteniendo equipmentSerialNumber y targetLoad. 
 El Event Handler para el EquipmentRecordRegisteredEvent debe actualizar el valor de preferredLoad 
para el equipment referenciado en caso el valor de targetLoad registrado en el equipmenRecord sea 
distinto. 
 Especifica que tanto Equipment Record como Equipment pertenecen a diferentes bounded contexts, 
por lo que se necesita un Anti-Corruption Layer (ACL) para que el bounded context que lo requiera, 
acceda a capacidades que exponga el otro bounded context como parte de la implementación de una 
característica requerida. 
 Especifica que tanto Equipment Record como Equipment son Aggregate Roots en sus respectivos 
bounded contexts, por lo que requiere contar con atributos de auditoría para registrar createdAt 
(fecha y hora de creación de registro) y updatedAt (fecha y hora de última actualización de registro), 
de uso interno y poblados de forma automática por el sistema al momento de las operaciones de 
creación o actualización. 
Durante la etapa de desarrollo, le asignan trabajar en específico sobre dos Endpoints: 
/api/v1/equipment-records 
/api/v1/equipments
Incluya como parte del desarrollo la implementación de todas las reglas de negocio.  
Equipment Records Endpoint ( /api/v1/equipment-records ) 
Debe exponer solo una operación en el RESTful API: agregar (POST) un equipment record. El valor id no se 
solicita, es autogenerado al momento de almacenar la información. Al agregar se debe retornar en el response 
el status 201 (created). Incluya en el response un objeto con el id generado y sus demás atributos, 
incluyendo los atributos de auditoría. 
Equipments Endpoint ( /api/v1/equipments ) 
Debe exponer solo una operación en el RESTful API: obtener (GET) los equipments. Debe retornar el conjunto 
de equipments almacenados actualmente. No incluya en el response los atributos de auditoría. 
Technical constraints 
1. Elabore la solución con Java 25, Spring Boot Framework 3.58 como development framework y Spring Data JPA 
como ORM. 
2. Cree su proyecto de software con el nombre eb<NRC>u<código-estudiante> (por ejemplo, eb7380u201621873). 
3. La información debe ser persistente en una base de datos relacional (MySQL), en un esquema  southern.  
4. Los packages de su solución deben tener como nombre raíz com.southerncoppercorp.platform.u<código-
estudiante> (por ejemplo, com.southerncoppercorp.platform.u201621873). 
5. Considere que los conceptos Equipment Record, OperationMode y EquipmentState pertenecen al 
bounded context monitoring y el concepto Equipment pertenece al bounded context inventory. 
6. Considere el bounded context shared para elementos base comunes/reutilizables que puedan ser aprovechados 
o extendidos por elementos en otros bounded contexts. El contenido del bounded context shared debe seguir las 
especificaciones del bounded context shared del proyecto de ejemplo learning center platform revisado en clase. 
7. Aplique buenas prácticas de Arquitectura de Software, enfoque de Domain-Driven Design, separación en 
bounded contexts, layered architecture (domain, application, interfaces, infrastructure), patrones de strategic y 
tactical Domain-Driven Design, patrón CQRS, patrón Anti-Corruption Layer (ACL), principios y patrones de diseño 
de software orientado a objetos, convenciones de nomenclatura en inglés, así como buenas prácticas de 
nomenclatura en Java (entre ellas Upper-Camel-Case para Clases, Lower-Camel-Case para atributos y métodos) y 
buenas prácticas para nomenclatura de objetos de Base de Datos (entre ellas snake case, tablas en plural, sin 
mnemónicos). 
8. Aplique reglas de object-relational mapping, implementando en shared un physical naming strategy que 
establezca de forma automática las convenciones de snake case para objetos de base de datos, así como plural 
para nombres de tablas. 
9. Utilice el patrón Assembler para el Object Mapping en la sección transform en interfaces layer.
10. Considere el bounded context shared para elementos base comunes/reutilizables que puedan ser aprovechados 
o extendidos por elementos en otros bounded contexts. El contenido del bounded context shared debe seguir las 
especificaciones del bounded context shared del proyecto de ejemplo learning center platform revisado en clase. 
11. Utilice minúsculas para los nombres de URL y términos compuestos separados por guión medio (-) para todos los 
endpoints. 
12. Utilice la biblioteca Lombok para el manejo de métodos constructores y de acceso en las clases de Java. 
13. Utilice records en vez de clases para almacenamiento de valores inmutables. 
14. Para los aggregates, incluya atributos de auditoría createdAt y updatedAt con valores poblados de forma 
automática por Spring Boot al momento de la creación.  
15. Documente su código con JavaDoc (ver referencias), colocando en inglés información de propósito para 
principales objetos de programación, así como propósito, parámetros y valor retornado en clases y métodos 
relevantes. Incluya como parte de la documentación sus nombres y apellidos como valor para @author.  
16. Incluya documentación de Endpoints con OpenAPI, proporcionando información a nivel general, de las 
operaciones, los requests y los posibles responses. 
17. Por defecto, todos los textos de mensajes deben ser en inglés. 
18. El API debe soportar los mensajes de error o validación en el response en los language Inglés (EN, EN-US) o 
Español (ES, ES-PE), según indique el parámetro Accept-Language en el header del request.   
19. Considere la gestión de excepciones en la aplicación, proporcionando Responses adecuados. 
20. Incluya en el archivo README.md, la información en inglés de la aplicación, descripción y su información como 
author. 
21. Empaquete su solución como un archivo .zip. (único formato válido) con el nombre eb<NRC>u<código-
estudiante>.zip (por ejemplo, eb7380u201621873.zip). 
22. Suba su archivo de solución en la Actividad indicada para el Examen final. 
NO forma parte del alcance del proyecto: 
1. Soporte de CORS. 
2. Security. 
3. Testing.
Anexos 
Anexos A. Referencias 
Comprimir y descomprimir archivos:  
https://support.microsoft.com/es-es/windows/comprimir-y-descomprimir-archivos-8d28fa72-f2f9-712f-67df-f80cf89fd4e5 
REST API Tutorial:  
https://restfulapi.net/ 
Project Lombok:  
https://projectlombok.org/ 
springdoc-openapi:  
https://springdoc.org/ 
Spring Data JPA - Reference Documentation:  
https://docs.spring.io/spring-data/jpa/docs/current/reference/html/#reference 
Class UUID:  
https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/UUID.html 
Online UUID Generator:  
https://www.uuidgenerator.net/version4 
How to Write Doc Comments for the Javadoc Tool:  
https://www.oracle.com/technical-resources/articles/java/javadoc-tool.html 
Formats for date and dateTime in JSON payloads 
https://www.geeksforgeeks.org/formats-for-date-and-datetime-in-json-payloads/ 
Get Date and Time From a Datetime String in Java 
https://www.baeldung.com/java-date-time-from-string 
Spring Data JPA Auditing:  
https://docs.spring.io/spring-data/jpa/reference/auditing.html#auditing.annotations 
How to validate MAC address using Regular Expression 
https://www.geeksforgeeks.org/dsa/how-to-validate-mac-address-using-regular-expression/ 
Criterio de 
Calificación 
Sobresaliente (S) 
Calificación 
C01. Building y 
ejecución  
Al abrir el proyecto y ordenar la ejecución, 
ésta se inicia sin problemas. El API es 
accesible en la ruta indicada. 2.0 puntos 
C02. First 
Endpoint 
El RESTful API expone el endpoint 
especificado en el enunciado. Se evidencia 
la funcionalidad de las operaciones 
solicitadas, proporcionando en cada caso 
los valores esperados y respondiendo 
adecuadamente ante las excepciones. Se 
evidencia la persistencia de los objetos 
solicitados, cumpliendo la estructura según 
enunciado, en una tabla nombrada según 
especificaciones, en base de datos 
relacional según enunciado en el esquema 
indicado. Se incluye documentación del 
Endpoint con OpenAPI.4.0 puntos 
C03. Second 
Items Endpoint 
El RESTful API expone el endpoint 
especificado en el enunciado. Se evidencia 
la funcionalidad de las operaciones 
solicitadas, proporcionando en cada caso 
los valores esperados y respondiendo 
adecuadamente ante las excepciones. Se 
evidencia la persistencia de los objetos 
solicitados, cumpliendo la estructura según 
enunciado, en una tabla nombrada según 
especificaciones, en base de datos 
relacional según enunciado en el esquema 
indicado. Se incluye documentación del 
Endpoint con OpenAPI.4.0 puntos 
C04. Business 
Rules 
El desarrollo incluye la implementación de 
reglas de negocio, cubriendo de forma 
completa las condiciones y escenarios 
establecidos, siendo éstas ejecutables, con 
adecuado manejo de excepciones, 
implementando éstas en las capas más 
adecuadas, aplicando convenciones y 
buenas prácticas.4.0 puntos 

C05. Code 
Organization  
El desarrollador organiza el código y los 
elementos de backend de la solución, 
aplicando buenas prácticas de Java, Spring 
Boot Framework y Domain-Driven Design, 
agrupando los elementos de la solución 
según convenciones, manteniendo 
organización de paquetes y carpetas 
recomendadas por el fabricante y buenas 
prácticas de la industria de software. 2.0 punto 
C06. Code 
Quality 
Utiliza para el backend el lenguaje de 
programación Java La codificación tiene un 
estilo claro, indentando los bloques de 
código según los estándares de 
programación correspondientes al 
lenguaje, aplicando una lógica consistente 
en los métodos, condicionales sin 
escenarios no contemplados, uso 
adecuado de reutilización de código para 
evitar redundancia. Aplica patrones de 
arquitectura y patrones de diseño. 
Distribuye el código en los niveles 
correspondientes, asignando lógica de 
persistencia, lógica de negocio, lógica de 
control, lógica de mapping y transferencia a 
las interfaces y clases que corresponden. 
Cumple de forma completa con los 
technical constraints.3.0 puntos 

C07. Naming 
Standards
El desarrollador aplica en todos los 
nombres de objetos de programación y 
base de datos como paquetes, 
componentes, interfaces, clases, objetos, 
variables, constantes, métodos, tablas, 
columas la nomenclatura en inglés y la 
nomenclatura estándar para identificadores 
de clases, objetos, miembros de 
programación, tablas, columnas, así como 
los recursos.
1.0 puntos
