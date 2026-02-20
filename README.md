# "Do I Need a Jacket" - Full Stack Application

This is a full-stack application that determines whether you need a jacket based on weather conditions at a specific location. It consists of a Kotlin/Spring Boot backend API and a JavaScript/HTML/CSS frontend.

## Table of Contents
- [Backend](#backend)
- [Frontend](#frontend)
- [Quick Run](#quick-run)
- [Why](#why)
- [Technical Details](#technical-details)

## Backend

This is a Kotlin-based application using Spring Boot and configured with docker compose.
It ships with two containers, one containing the Spring Boot application and another with a PostgreSQL database.

The application exposes a single GET HTTP endpoint that provided coordinates as input, calculates if in that location 
a person needs a jacket to protect themselves from the cold or wet weather.

### Quick run

The application can be run as a docker-compose service.
It spins up a db container and an application container that depends on the db. The application is using liquibase for
database change management.

`docker-compose build`

`docker-compose up [-d]`

### Some technical details
- The application uses JVM 21 with Virtual Threads enabled as I wanted to compare performance between physical threads and
virtual ones.
- It integrates with the service [Open Meteo](https://open-meteo.com/) but using load testing profile it relies on a fake
implementation to avoid running out of request quota.
- It ships with a basic jmeter test suite

## Frontend

A simple web interface built with HTML, CSS, and JavaScript that allows users to input their location coordinates and 
get a recommendation on whether they need a jacket.
This solution is using Parcel.

Once deployed the web page can be found in http://localhost:1234.

### Features
- User-friendly interface with location input fields
- Geolocation button to automatically detect user's location
- Visual display of jacket recommendation with descriptive text
- Responsive design that works on desktop and mobile devices

### How to Use
1. Enter your location coordinates (longitude and latitude) in the input fields
2. Click "Submit" to get your jacket recommendation
3. Alternatively, click "Use my Location" to automatically detect your current location

The frontend communicates with the backend API at `http://doineedajacket-backend:8081` when deployed together in Docker.

## Why

I was tired of every morning having to check the temperature for the day. This is particularly annoying when in the
morning it is sunny but later in the day it gets cold or rainy.

I built this small application to refresh my skills on Spring Boot, Containerization, Clean Architecture and Load Testing.

## Future
- Create an android app that relies on this API.
- Use an LLM agent to interpret OpenMeteo results and properly assess if the client needs or not a jacket.
