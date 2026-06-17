package com.ecommerce.writer

import org.apache.spark.sql.DataFrame

object ProductMetrics1HWriter {


  def write(df: DataFrame): Unit = {

    df.writeStream
      .foreachBatch{ (batchDF: DataFrame, bathcID: Long) =>

        batchDF.write
          .format("jdbc")
          .option("url","jdbc:postgresql://localhost:5433/ecommerce")
          .option("dbtable","product_metrics_1h")
          .option("user","dataeng")
          .option("password","**********")
          .option("driver","org.postgresql.Driver")
          .mode("append")
          .save()
      }
      .outputMode("update")
      .option("checkpointLocation","checkpoints/product_metrics_1h")
      .start()

  }

}
