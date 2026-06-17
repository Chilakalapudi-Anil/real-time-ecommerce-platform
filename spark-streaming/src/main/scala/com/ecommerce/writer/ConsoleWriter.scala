package com.ecommerce.writer

import org.apache.spark.sql.DataFrame

object ConsoleWriter {

  def write(df: DataFrame): Unit = {

    val query = df.writeStream
      .format("console")
      .outputMode("append")
      .start

    query.awaitTermination()
  }

}
