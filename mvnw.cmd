@REM Maven Wrapper script for Windows
@echo off
if "%OS%"=="Windows_NT" setlocal

set ERROR_CODE=0

if "%JAVA_HOME%"=="" (
  echo Error: JAVA_HOME is not set.
  set ERROR_CODE=1
  goto end
)

set MAVEN_PROJECTBASEDIR=%~dp0
set WRAPPER_JAR="%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.jar"
set WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain

if not exist %WRAPPER_JAR% (
  echo Downloading Maven wrapper...
  powershell -Command "Invoke-WebRequest -Uri 'https://repo.maven.apache.org/maven2/io/takari/maven-wrapper/0.5.6/maven-wrapper-0.5.6.jar' -OutFile %WRAPPER_JAR%"
)

"%JAVA_HOME%\bin\java" -classpath %WRAPPER_JAR% "-Dmaven.multiModuleProjectDirectory=%MAVEN_PROJECTBASEDIR%" %WRAPPER_LAUNCHER% %*
if ERRORLEVEL 1 set ERROR_CODE=1

:end
exit /B %ERROR_CODE%
