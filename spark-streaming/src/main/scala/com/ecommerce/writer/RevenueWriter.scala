package com.ecommerce.writer

import org.apache.spark.sql.DataFrame

object RevenueWriter {

  def write(df: DataFrame): Unit = {

    df.writeStream
      .outputMode("complete")
      .foreachBatch { (batchDF: DataFrame, batchID: Long) =>

        if(!batchDF.isEmpty) {
          println(s"Revenue Batch: $batchID")

          batchDF.show(false)

          batchDF.write
            .format("jdbc")
            .option("url","jdbc:postgresql://localhost:5433/ecommerce")
            .option("dbtable","revenue_metrics")
            .option("user","dataeng")
            .option("password","*********")
            .option("Driver","org.postgresql.Driver")
            .mode("overwrite")
            .save()
        }
        else {
          println(s"Skipping Empty Revenue Batch: $batchID")
        }

      }
      .option(
        "checkpointLocation",
        "checkpoints/revenue"
      )
      .start()



  }

}
