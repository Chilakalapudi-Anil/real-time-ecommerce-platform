package com.ecommerce.processor

import org.apache.spark.sql.DataFrame
import org.apache.spark.sql.functions._

object ProductMetricsProcessor {

  def process(df: DataFrame): DataFrame = {

    df.groupBy("product_id")
      .agg(
        sum("amount").as("total_revenue"),
        count("*").as("total_orders"),
        avg("amount").as("average_price")
      )

  }

}
