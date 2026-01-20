@echo off
echo Cleaning and Building...
call mvnw clean package -DskipTests
cd target

for %%f in (guessing*.jar) do (
    echo Starting %%f...
    java -jar "%%f"
    goto :end
)

:end
pause