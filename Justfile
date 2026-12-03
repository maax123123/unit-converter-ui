#!/usr/bin/env just --justfile
set dotenv-load

default:
    just --list

release version:
    just build
    gh release create v{{version}} ./out/artifacts/UIConverter_jar/UIConverter.jar --title "Release v{{version}}" --generate-notes

# maven build without tests
build:
   mvn -DskipTests clean package

# dump compile dependencies to dependencies.txt
dependencies:
  mvn dependency:tree -Dscope=compile > dependencies.txt

# dump dependencies updates to updates.txt
updates:
  mvn versions:display-dependency-updates > updates.txt    