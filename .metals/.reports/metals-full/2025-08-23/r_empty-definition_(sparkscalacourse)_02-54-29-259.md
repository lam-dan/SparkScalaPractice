error id: file://<WORKSPACE>/src/main/scala/com/sundogsoftware/spark/LearningScala1.worksheet.sc:
file://<WORKSPACE>/src/main/scala/com/sundogsoftware/spark/LearningScala1.worksheet.sc
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -theUltimateAnswer.
	 -theUltimateAnswer#
	 -theUltimateAnswer().
	 -scala/Predef.theUltimateAnswer.
	 -scala/Predef.theUltimateAnswer#
	 -scala/Predef.theUltimateAnswer().
offset: 837
uri: file://<WORKSPACE>/src/main/scala/com/sundogsoftware/spark/LearningScala1.worksheet.sc
text:
```scala
// Values are immutable constants

val hello: String = "Hola!"

// Variables are mutable
var helloThere: String = hello
helloThere = hello + " There!"
println(helloThere)

val immutableHelloThere = hello + " There"
println(immutableHelloThere)

// Data Types
val numberOne: Int = 1
val truth: Boolean = true
val letterA: Char = 'a'
val pi: Double = 3.14159265
val piSinglePrecision: Float = 3.14159265f
val bigNumber: Long = 123456789
val smallNumber: Byte = 127

println("Here is a mess: " + numberOne + truth + letterA + piSinglePrecision)
println(f"Pi is about $piSinglePrecision%.3f")
println(f"Zero padding on the left: $numberOne%05d")

println(s"I can use the s prefix to use variables like $numberOne $letterA")
println(s"The s prefix isn't limited to variables; I can include any expression. Like ${1+2}")

val theUltimateAnswer@@: String = "To life, the universe, "
val pattern = """.*([\d]+).*""".r
val pattern(answerString) = theUltimateAnswer



// Functional Programming Language
// Imagine having a variable that has many threads
// What happens if one thread is trying to change that variable
// at the same time another thread is trying to change that variable
// results become undefined
// So we avoid race conditions by using immutable constants whenver possible
// If our functions only process immutable data, we avoid all those thread saftey and race conditions
// 
```


#### Short summary: 

empty definition using pc, found symbol in pc: 