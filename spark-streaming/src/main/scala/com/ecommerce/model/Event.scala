package com.ecommerce.model

case class Event(
                  userId: Long,
                  productId: Long,
                  eventType: String,
                  amount: Double,
                  eventTime: String
                )
