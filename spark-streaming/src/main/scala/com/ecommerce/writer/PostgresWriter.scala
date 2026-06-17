package com.ecommerce.writer

import org.apache.spark.sql.DataFrame

object PostgresWriter {

  def write(df: DataFrame): Unit = {

    df.writeStream
      .foreachBatch { (batchDF: DataFrame, batchId: Long) =>

        if(!batchDF.isEmpty) {

          println(s"Writing Batch: $batchId")

          batchDF.show(false)

          batchDF.write
            .format("jdbc")
            .option(
              "url",
              "jdbc:postgresql://localhost:5433/ecommerce"
            )
            .option("dbtable","purchase_events")
            .option("user","dataeng")
            .option("password","*********")
            .option("driver","org.postgresql.Driver")
            .mode("append")
            .save()

        }
        else {
          println(s"Skipping Empty Batch: $batchId")
        }


      }
      .option(
        "checkpointLocation",
        "checkpoints/purchase"
      )
      .start()


  }

}
