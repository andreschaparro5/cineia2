# CINEIA 
## Sistema de recomendación de peliculas con IA

### ¿Cómo compilar? 
Para compilar primero necesita instalar las dependencias necesarias en su sistema.

Para distribuciones basadas en Arch Linux:

```bash
sudo pacman -S jdk24-openjdk maven git 
```

* java: >= 24 
* maven: >= 3.9.11
* git: >= 2.51.0

Luego puede proceder a clonar este repositorio con: 
```bash
git clone https://git.disroot.org/AndresChaparro/cineia.git
```

Ir a la carpeta del proyecto.

```bash
cd cineia
```

Instale las dependencias:

```bash
mvn clean
```

Compile con:

```bash
mvn compile
```

Esto generará una carpeta target/ donde encontrará los .class

También puede generar el .jar con:

```bash
mvn package
```

### ¿Cómo ejecutar? 
Para ejecutar un proyecto maven con javafx debe ejecutar el siguiente comando en bash:

```bash
mvn javafx:run
```

O si lo prefiere desde el .jar:

```bash
java -jar target/cineia.jar
```


Este programa esta licenciado bajo la GNU-GPL-V3 y es Software Libre.
