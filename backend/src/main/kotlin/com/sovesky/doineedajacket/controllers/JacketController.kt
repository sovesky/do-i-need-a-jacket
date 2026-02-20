package com.sovesky.doineedajacket.controllers

import com.sovesky.doineedajacket.core.domain.JacketInquiryResponse
import com.sovesky.doineedajacket.core.usecases.JacketInquiry
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(JacketController.BASE_URL)
@Validated
class JacketController(
    private val jacketInquiry: JacketInquiry,
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    companion object {
        const val BASE_URL = "/doineedajacket"
    }

    @GetMapping
    @CrossOrigin // FIXME - this is a hammered solution for calls from localhost
    fun handleJacketInquiry(
        @RequestParam("x") x: String,
        @RequestParam("y") y: String,
    ): ResponseEntity<JacketInquiryResponse> {
        logger.info("Beginning new GET request...")
        val result = jacketInquiry.doJacketInquiry(x.toDouble(), y.toDouble())
        return ResponseEntity(result, HttpStatus.OK)
    }
}
