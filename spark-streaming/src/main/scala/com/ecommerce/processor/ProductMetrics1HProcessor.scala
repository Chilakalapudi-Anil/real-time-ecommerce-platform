package com.ecommerce.processor

import org.apache.spark.sql.DataFrame
import org.apache.spark.sql.functions._

object ProductMetrics1HProcessor {

  def process(df: DataFrame): DataFrame = {

    val dfWithTime = df.withColumn(
      "event_time",
      to_timestamp(col{"event_time"})
    )

    val productMetrics1H = dfWithTime
      .withWatermark("event_time","15 minutes")
      .groupBy(
        window(col("event_time"),"1 hour"),
        col("product_id")
      )
      .agg(
        count("*").as("total_orders"),
        sum("amount").as("total_revenue"),
        avg("amount").as("avg_price")
      )

    val finalDF = productMetrics1H.select(
      col("window.start").as("window_start"),
      col("window.end").as("window_end"),
      col("product_id"),
      col("total_orders"),
      col("total_revenue"),
      col("avg_price")
    )

    finalDF

  }

}
