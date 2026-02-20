package com.sovesky.doineedajacket.dataproviders.persistence

import org.springframework.data.relational.core.mapping.event.BeforeConvertCallback
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class UuidIdGenerator : BeforeConvertCallback<TemperatureLogs> {
    override fun onBeforeConvert(aggregate: TemperatureLogs): TemperatureLogs {
        if (aggregate.id == null) {
            return aggregate.copy(id = UUID.randomUUID())
        }
        return aggregate
    }
}
