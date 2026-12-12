@echo off
TITLE TN Govt Exam Checker - Spring Boot + Undertow
echo ===================================================
echo Starting TN Exam Eligibility Checker (Spring Boot + Undertow)
echo URL: http://localhost:8080/
echo ===================================================

SET "JAVA_HOME=C:\Users\ELCOT\.p2\pool\plugins\org.eclipse.justj.openjdk.hotspot.jre.full.win32.x86_64_21.0.11.v20260515-1531\jre"
SET "PATH=C:\Users\ELCOT\maven\apache-maven-3.9.6\bin;%JAVA_HOME%\bin;%PATH%"

cd /d "%~dp0"
mvn spring-boot:run
