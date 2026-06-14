import scala.io.StdIn._


object simplecalculator{
    def add(a: Double, b: Double): Double = {
        a + b
    }
    def subtract(a: Double, b: Double): Double = {
        a - b
    }

    def multiply(a: Double, b: Double ) : Double = {
        a * b
    }

    def divide (a: Double, b: Double): Double = {
         if (b !=0){
            a / b
         }
         else {
            println("error bud")
            0.0
         }
         }
    }

    object Main {
        def main(args: Array[String]): Unit = {
            var a = readDouble()
            var b = readDouble()
            var operator = readLine()
            var result = operator match {
                case "add" => simplecalculator.add (a,b)
                case "subtract"=> simplecalculator.subtract (a,b)
                case "multiply"=> simplecalculator.multiply (a,b)
                case "divide" => simplecalculator.divide (a,b)
                case _ => 0.0
            }
            println (result)
            }
        }