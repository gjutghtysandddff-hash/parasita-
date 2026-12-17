@echo off
title Compilar PARASITA
java -version
if errorlevel 1 (echo Java 17 nao encontrado. Instale o JDK 17 e marque Add to PATH. & pause & exit /b 1)
gradle build
if errorlevel 1 (echo Build falhou. Copie o erro completo. & pause & exit /b 1)
echo JAR esperado em build\libs\parasita-1.0.0.jar
pause
