# Clientes Service

API REST para la gestión de clientes en un banco.  
Versión actual: **v1.0.0** (CRUD completo de clientes)

---

## Servicios externos necesarios

Para correr esta aplicación, necesitás tener los siguientes servicios levantados:

### PostgreSQL
- Host: `localhost`
- Puerto: `7777`
- Usuario: `postgres`
- Contraseña: `postgres`
- Base de datos: `postgres`
> Nota: Asegurate de que tu base de datos ya exista y tenga los datos necesarios.

### Redis
- Host: `localhost`
- Puerto: `6379`
> Nota: Redis se utiliza para caché de clientes. No se levanta un nuevo contenedor para no perder los datos existentes.

---

## Cómo ejecutar la aplicación

1. Clonar el repositorio:

```bash
git clone https://github.com/tuusuario/clientes-service.git
cd clientes-service
 