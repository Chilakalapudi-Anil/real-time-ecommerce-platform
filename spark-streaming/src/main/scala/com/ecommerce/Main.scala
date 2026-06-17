package com.ecommerce

import com.ecommerce.processor.{EventProcessor, ProductMetrics1HProcessor, ProductMetricsProcessor, RevenueProcessor}
import com.ecommerce.streaming.KafkaStreamReader
import com.ecommerce.utils.SparkSessionFactory
import com.ecommerce.writer.{ConsoleWriter, PostgresWriter, ProductMetrics1HWriter, ProductMetricsWriter, RevenueWriter}
import org.apache.spark.sql.functions.col

object Main {

  def main(args: Array[String]): Unit = {

    val spark = SparkSessionFactory.create()

    spark.sparkContext.setLogLevel("ERROR")

    java.util.TimeZone.setDefault(
      java.util.TimeZone.getTimeZone("Asia/Kolkata")
    )

    spark.conf.set(
      "spark.sql.session.timeZone",
      "Asia/Kolkata"
    )

    val rawKafkaDF = KafkaStreamReader.read(spark)

    val processedDF = EventProcessor.process(rawKafkaDF)

    val purchasedDF = processedDF.filter(col("event_type") === "purchase")

    val revenueDF = RevenueProcessor.process(purchasedDF)

    val productMetricsDF = ProductMetricsProcessor.process(purchasedDF)

    val productMetrics1HDF = ProductMetrics1HProcessor.process(purchasedDF)

    PostgresWriter.write(purchasedDF)

    RevenueWriter.write(revenueDF)

    ProductMetricsWriter.write(productMetricsDF)

    ProductMetrics1HWriter.write(productMetrics1HDF)



    spark.streams.awaitAnyTermination()



  }


}
