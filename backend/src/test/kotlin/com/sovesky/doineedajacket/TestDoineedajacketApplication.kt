package com.sovesky.doineedajacket

import com.sovesky.doineedajacket.configs.TestcontainersConfiguration
import org.springframework.boot.fromApplication
import org.springframework.boot.with

fun main(args: Array<String>) {
    fromApplication<DoineedajacketApplication>().with(TestcontainersConfiguration::class).run(*args)
}
