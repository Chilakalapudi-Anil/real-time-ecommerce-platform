package com.ecommerce.processor

import org.apache.spark.sql.DataFrame
import org.apache.spark.sql.functions._

object RevenueProcessor {

  def process(df: DataFrame): DataFrame = {
    df.groupBy()
      .agg(
        sum("amount").as("total_revenue"),
        count("*").as("total_orders"),
        avg("amount").as("average_order_value")
      )
  }

}
