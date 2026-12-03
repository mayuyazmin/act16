# RESPUESTAS – Actividad 16

## Parte 1
**¿Qué cambiaste en el proyecto para pasar de consola a web? ¿Tuviste que tocar alguna clase de lógica o de persistencia? ¿Por qué?**

(escribí acá tu respuesta con tus palabras)
para pasar de consola a web, cambié la parte que muestra los datos. en vez de usar el main, ahora se usan servlets y jsp. también modifiqué el pom.xml, agregué la carpeta webapp y configuré tomcat para que funcione como aplicación web.

las clases de lógica y persistencia no las tuve que cambiar, porque siguen funcionando igual. no importa si las llama el main o un servlet, ya que no dependen de cómo se muestran los datos.
## Parte 3
**Qué pasa en cada caso:**

1. Letras en el campo Edad desde el navegador: me aparece un msj de por favor pone un numero
2. Bruno, alta de artista con edad = abc: me aparece este msj 500 Internal Server Error

3. Bruno, alta de artista con nombre vacío: tambien me aparece 500 Internal Server Error


**Si el formulario no deja escribir letras en la edad, ¿para qué validar en el Servlet?**

(escribí acá tu respuesta con tus palabras)
porque el Servlet recibe cosas de cualquier lado, y si no se controlan, el programa se rompe.