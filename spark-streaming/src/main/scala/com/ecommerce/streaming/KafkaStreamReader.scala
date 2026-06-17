package com.ecommerce.streaming


import org.apache.spark.sql.{DataFrame, SparkSession}

object KafkaStreamReader {

  def read(spark: SparkSession): DataFrame = {

    spark.sparkContext.setLogLevel("ERROR")

    val kafkaDF = spark.readStream
      .format("kafka")
      .option("kafka.bootstrap.servers","localhost:9092")
      .option("subscribe","ecommerce-events")
      .option("startingOffsets","latest")
      .load()

    kafkaDF

  }




}
