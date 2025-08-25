package com.sundogsoftware.spark

import org.apache.spark._
import org.apache.spark.SparkConf
import org.apache.log4j._

object HelloWorld {

  /** Our main function where the action happens */
  def main(args: Array[String]) {

    // Set the log level to only print errors
    Logger.getLogger("org").setLevel(Level.ERROR)

    // Create a SparkConf object to configure the Spark context.
    val conf = new SparkConf().setAppName("HelloWorld").setMaster("local[*]").set("spark.driver.bindAddress", "localhost")

    // Create a SparkContext using the configuration
    val sc = new SparkContext(conf)

    // Load each line of my book into an RDD
    val lines = sc.textFile("data/book.txt")

    // Count up the lines
    val numLines = lines.count()

    println("Hello world! The book file has " + numLines + " lines.")
  }

}
