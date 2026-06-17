package com.ecommerce.writer

import org.apache.spark.sql.DataFrame

object ProductMetricsWriter {

  def write(df: DataFrame): Unit = {

    df.writeStream
      .outputMode("complete")
      .foreachBatch { (batchDF: DataFrame, batchID: Long) =>
        if(!batchDF.isEmpty) {
          println(s"Writing Product Metrics Batch: $batchID")

          batchDF.write
            .format("jdbc")
            .option("url","jdbc:postgresql://localhost:5433/ecommerce")
            .option("dbtable","product_metrics")
            .option("user","dataeng")
            .option("password","*********")
            .option("driver","org.postgresql.Driver")
            .mode("overwrite")
            .save()
        }
      }
      .option(
        "checkpointLocation",
        "checkpoints/product"
      )
      .start()



  }

}
