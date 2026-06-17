package com.ecommerce.utils

import org.apache.spark.sql.SparkSession

object SparkSessionFactory {

  def create(): SparkSession = {

    SparkSession
      .builder()
      .appName("RealTimeECommercePlatform")
      .master("local[*]")
      .config("spark.sql.shuffle.partitions", "4")
      .getOrCreate()

  }

}
