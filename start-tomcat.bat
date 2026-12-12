@echo off
SET JAVA_HOME=C:\Users\ELCOT\.p2\pool\plugins\org.eclipse.justj.openjdk.hotspot.jre.full.win32.x86_64_21.0.11.v20260515-1531\jre
SET CATALINA_HOME=C:\Users\ELCOT\Downloads\apache-tomcat-10.1.59-windows-x64\apache-tomcat-10.1.59
SET CATALINA_BASE=%CATALINA_HOME%

"%JAVA_HOME%\bin\java.exe" ^
  -Dcatalina.home="%CATALINA_HOME%" ^
  -Dcatalina.base="%CATALINA_BASE%" ^
  -Djava.io.tmpdir="%CATALINA_HOME%\temp" ^
  -cp "%CATALINA_HOME%\bin\bootstrap.jar;%CATALINA_HOME%\bin\tomcat-juli.jar" ^
  org.apache.catalina.startup.Bootstrap start >> "d:\JAva project\tomcat-output.log" 2>&1
