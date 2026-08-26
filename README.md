# Specialty Coffee Roasters — Arquitectura Hexagonal

## Integrante
- Ricardo Amortegui Espinosa

## PREGUNTAS

**1. Si el día de mañana la tostaduría decide cambiar la base de datos en memoria por PostgreSQL, 
¿qué carpetas o clases de tu proyecto tendrías que modificar y cuáles se mantendrían intactas?**

Solo tocaría cosas de infraestructura: cambiar la conexión en `application.properties` 
(la URL, el usuario y la contraseña) y cambiar la dependencia de H2 por la de PostgreSQL en el `pom.xml`.
Todo lo demás se queda igual: las clases `Order` y `CoffeeBean`, las validaciones de negocio, 
y el caso de uso que procesa el pedido no cambian ni una línea, porque ninguna de ellas sabe (ni le importa) en qué base de datos se están guardando los datos.

**2. ¿Por qué es importante que el `ProcessCoffeeOrderUseCase` 
no conozca la existencia del adaptador de persistencia?**

Porque el caso de uso solo necesita saber que existe "una forma de consultar inventario y guardar pedidos" 
(a través de la interfaz), no cuál tecnología hace ese trabajo por detrás.
Si el caso de uso dependiera directamente del adaptador concreto, cualquier cambio
en cómo guardamos los datos obligaría también a modificar la lógica de negocio, lo cual es riesgoso e innecesario. 
Al depender solo de la interfaz, podemos cambiar la tecnología de persistencia 
sin tocar ni arriesgar las reglas que deciden si un pedido se confirma o se rechaza.