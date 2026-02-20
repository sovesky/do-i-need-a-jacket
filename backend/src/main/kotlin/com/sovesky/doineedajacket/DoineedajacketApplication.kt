package com.sovesky.doineedajacket

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.openfeign.EnableFeignClients

@SpringBootApplication
@EnableFeignClients
class DoineedajacketApplication

fun main(args: Array<String>) {
    runApplication<DoineedajacketApplication>(*args)
}
