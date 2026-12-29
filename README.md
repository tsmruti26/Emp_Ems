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

## Load test results
Local run on one machine, 29 December 2026: 100 users, 10 concurrent threads.

| Measure | Result |
|---|---|
| Registrations succeeded | 100/100 in 9.6 s |
| Logins succeeded | 100/100 |
| Login throughput | 9.2 per second |
| Median login and dashboard time | 0.99 s |
| 95th percentile | 1.73 s |

These are local figures for a small run, not a measure of production capacity.

**Deployed app:** https://emp-i5z1fpkhx-smt-855d.vercel.app/register

## Database connection
The app reads `EMS_DB_USER`, `EMS_DB_PASSWORD` and optionally `EMS_DB_URL`. Never commit real credentials.

### Local database (MySQL)
Default URL: `jdbc:mysql://localhost:3306/emsdb?createDatabaseIfNotExist=true`

```powershell
Get-Service *mysql*
$mysql = (Get-ChildItem "C:\Program Files\MySQL" -Filter mysql.exe -Recurse | Select-Object -First 1).FullName
& $mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS emsdb; SHOW DATABASES;"

$env:EMS_DB_USER = "root"
$env:EMS_DB_PASSWORD = Read-Host "MySQL password"
```

### Deployed database (TiDB Cloud)
Get the host and user from **Connect** in TiDB Cloud.

```powershell
Invoke-WebRequest https://letsencrypt.org/certs/isrgrootx1.pem -OutFile "$env:TEMP\isrgrootx1.pem"
& $mysql -h YOUR_HOST -P 4000 -u "YOUR_USER" -p --ssl-mode=VERIFY_IDENTITY "--ssl-ca=$env:TEMP\isrgrootx1.pem" -e "CREATE DATABASE IF NOT EXISTS emsdb;"

vercel env add EMS_DB_URL --environment production
vercel env add EMS_DB_USER --environment production
vercel env add EMS_DB_PASSWORD --environment production
vercel --prod
```

`EMS_DB_URL` format: `jdbc:mysql://YOUR_HOST:4000/emsdb?sslMode=VERIFY_IDENTITY`

## Load testing
Run against the **local** app only:

```powershell
python loadtest.py 100
```

Test on 29 December 2026: local machine, local MySQL, 100 users, 10 concurrent threads.

| Measure | Result |
|---|---|
| Registrations succeeded | 100/100 |
| Registration time | 9.6 s (about 10 per second) |
| Logins succeeded | 100/100 |
| Login throughput | 9.2 per second |
| Median login and dashboard time | 0.99 s |
| 95th percentile | 1.73 s |

The deployed app has not been load tested.

Remove test users:

```sql
DELETE FROM emsdb.users WHERE loginId LIKE 'loadtest%';
```

