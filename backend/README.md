# "Do I Need a Jacket" API

This is a Kotlin-based application using Spring Boot and configured with docker compose.
It ships with two containers, one containing the Spring Boot application and an embedded Postgre dependency.

The application exposes a single GET HTTP endpoint that provided coordinates calculates if in that location a person 
needs a jacket to protect themselves from the cold or wet weather.

## Quick run

The application can be run as a docker-compose service. 
It spins up a db container and an application container that depends on the db. The application is using liquibase for 
database change management.

To quickly run:

`docker-compose build`

`docker-compose up [-d]`


## Why
I was tired of every morning having to check the temperature for the day. This is particularly annoying when in the 
morning it is sunny but later in the day it gets cold or rainy.

I built this small application to refresh my skills on Spring Boot, Containerization, Clean Architecture and Load Testing.

## Some technical details
- The application uses JVM 21 with Virtual Threads enabled as I wanted to compare performance between physical thread and 
virtual ones.
- It integrates with the service [Open Meteo](https://open-meteo.com/) but using load testing profile it relies on a fake
implementation to avoid running out of request quota.
- It ships with a basic jmeter test suite

## Future
- Create an android app that relies on this API.
