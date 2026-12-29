# Employee Management System

Java web app using Spring MVC, Hibernate, JSP and MySQL.

## Features
- Employee registration and login
- Dashboard with employee counts and a gender chart
- Table search and sorting
- Password strength meter
- PBKDF2 password hashing, CSRF protection, security headers and login lockout

## Requirements
- JDK 11 or later
- Maven
- Apache Tomcat 9 (not 10, since the app uses `javax.servlet`)
- MySQL on port 3306

## Run (PowerShell)
Change the two folder paths to match your machine.

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
$env:CATALINA_HOME = "C:\path\to\apache-tomcat-9"
$env:EMS_DB_USER = "root"
$env:EMS_DB_PASSWORD = Read-Host "MySQL password"

mvn clean package
if ($LASTEXITCODE -eq 0) {
    Remove-Item "$env:CATALINA_HOME\webapps\ems" -Recurse -Force -ErrorAction SilentlyContinue
    Copy-Item target\ems.war "$env:CATALINA_HOME\webapps\"
    & "$env:CATALINA_HOME\bin\startup.bat"
}
```

Open http://localhost:8080/ems/login. The `emsdb` database is created automatically.

Stop the server:

```powershell
& "$env:CATALINA_HOME\bin\shutdown.bat"
```

## Load test
Needs Python 3 and the app running locally.

```powershell
python loadtest.py 100
```

It registers that many dummy users, then logs them in using 10 threads and reports throughput and response times.

Remove the dummy users afterwards:

```sql
DELETE FROM emsdb.users WHERE loginId LIKE 'loadtest%';
```

## Known limitations
- Any logged-in user can see all users' details
- The user list has no pagination
- Runs over HTTP, so it is for local use only
