package com.sovesky.doineedajacket.core.usecases

import com.sovesky.doineedajacket.core.domain.JacketInquiryResponse

interface JacketInquiry {
    fun doJacketInquiry(
        x: Double,
        y: Double,
    ): JacketInquiryResponse
}
