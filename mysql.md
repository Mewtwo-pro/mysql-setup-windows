# primera terminal como administrador
```

taskkill /F /IM mysqld.exe
cd "C:\Program Files\MySQL\MySQL Server 8.0\bin"
mysqld --datadir="C:\Program Data\MySQL\MySQL Server 8.0\Data" --skip-grant-tables --shared-memory


```
# segunda terminal como administrador

```
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -u root


-- 1. Recargar los privilegios para habilitar la edición de usuarios
FLUSH PRIVILEGES;

-- 2. Cambiar la contraseña (reemplace NuevaClave123 por su contraseña deseada)
ALTER USER 'root'@'localhost' IDENTIFIED BY 'NuevaClave123';

-- 3. Asegurar la aplicación de los cambios y salir
FLUSH PRIVILEGES;
EXIT;

```

# reactivar el servicio de MySQL

```

Paso 1: Iniciar el servicio desde Windows
Presiona las teclas Windows + R en tu teclado, escribe services.msc y presiona Enter.

En la lista de servicios que aparece, busca el que se llama MySQL80.

Haz clic derecho sobre MySQL80 y selecciona Iniciar (o Arrancar).

Espera a que la barra de progreso termine y asegúrate de que el estado cambie a "En ejecución".
```


# entrar a MySQL
```

\sql
\connect root@localhost
```

# ejecutar archivo .sql

```

source C:/Users/dsi/Desktop/sqljava/mysqljava/basic.sql
```
# compilar java comandos
```
javac -cp ".;mysql-connector-j-8.0.33.jar" PasteleriaUI.java
```


# ejecutar java comandos
```
javac -cp ".;mysql-connector-j-8.0.33.jar" PasteleriaUI.java

```


