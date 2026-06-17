package com.ecommerce.processor

import org.apache.spark.sql.functions.{col, from_json, to_timestamp}
import org.apache.spark.sql.DataFrame
import org.apache.spark.sql.types.{DoubleType, IntegerType, StringType, StructField, StructType}

object EventProcessor {

  val eventSchema = StructType(
    Seq(
      StructField("user_id",IntegerType),
      StructField("product_id",IntegerType),
      StructField("event_type",StringType),
      StructField("amount",DoubleType),
      StructField("event_time",StringType)
    )
  )

  def process(df: DataFrame): DataFrame = {

    val jsonDF = df.selectExpr(
      "CAST(value AS STRING) as json_string"
    )

    val parsedDF = jsonDF
      .select(
        from_json(
          col("json_string"),
          eventSchema
        ).alias("data")
      )
      .select("data.*")

    parsedDF


  }

}
