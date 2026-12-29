# Employee Management System

A Java web application for user registration, login, and viewing registered users. It uses Spring MVC, Hibernate, MySQL, and JSP.

## Requirements

- JDK 25
- Apache Maven
- MySQL Server
- Apache Tomcat 9 (the application uses the `javax.servlet` API)

## Configure MySQL

The application connects to MySQL on `localhost:3306` as `root`. Before running it, edit `src/main/java/com/ems/AppConfig.java` and replace `CHANGE_ME` with your MySQL password. The application uses the `emsdb` database and creates/updates its tables through Hibernate when it starts.

Do not commit real database credentials to a public repository. For shared or production use, move the credentials into environment-based configuration.

## Build

From the project directory, run:

```sh
mvn clean package
```

Maven creates `target/ems.war`.

## Run with Tomcat

1. Start MySQL Server.
2. Copy `target/ems.war` into Tomcat 9's `webapps` directory.
3. Start Tomcat (`bin/startup.sh` on Linux/macOS or `bin\startup.bat` on Windows).
4. Open [http://localhost:8080/ems/](http://localhost:8080/ems/) in a browser.

The root page opens registration. After registering, sign in at `/ems/login`. The welcome page lists registered users, and `/ems/logout` ends the session.

## Main routes

| Route | Description |
| --- | --- |
| `/` or `/register` | Registration form |
| `/login` | Login form |
| `/welcome` | Signed-in user page and registered users list |
| `/logout` | End the current session |

## One-command run (Linux/macOS)

With MySQL running, the database password configured, and `CATALINA_HOME` pointing to Tomcat 9, build, deploy, and start the app from the project directory with:

```bash
mvn clean package && cp target/ems.war "$CATALINA_HOME/webapps/" && "$CATALINA_HOME/bin/startup.sh"
```

Then open [http://localhost:8080/ems/](http://localhost:8080/ems/).
