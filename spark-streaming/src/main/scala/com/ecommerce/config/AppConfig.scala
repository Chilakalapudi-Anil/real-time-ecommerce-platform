package com.ecommerce.config

object AppConfig {

  val kafkaBootstrapServers = "localhost:9092"

  val kafkaTopic = "ecommerce-events"

  val postgresUrl =
    "jdbc:postgresql://localhost:5432/ecommerce"

  val postgresUser = "dataeng"

  val postgresPassword = "*********"

}
