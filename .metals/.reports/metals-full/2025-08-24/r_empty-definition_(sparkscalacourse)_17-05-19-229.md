error id: file://<WORKSPACE>/src/main/scala/com/sundogsoftware/spark/LearningScala4.sc.worksheet.sc:
file://<WORKSPACE>/src/main/scala/com/sundogsoftware/spark/LearningScala4.sc.worksheet.sc
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -iHateThrees/contains.
	 -iHateThrees/contains#
	 -iHateThrees/contains().
	 -scala/Predef.iHateThrees.contains.
	 -scala/Predef.iHateThrees.contains#
	 -scala/Predef.iHateThrees.contains().
offset: 1403
uri: file://<WORKSPACE>/src/main/scala/com/sundogsoftware/spark/LearningScala4.sc.worksheet.sc
text:
```scala
// Data Structures

/// Tuples
/// Immutable Lists

val captainStuff = ("Pixcard", "Enterprise-D", "NCC-1701-D")
print(captainStuff)

// Refer to idividual fields with ONE-BASED index
println(captainStuff._1)
println(captainStuff._2)
println(captainStuff._3)

val picardShip = "Picard" -> "Enterprise-D"
println(picardShip._2)

val aBunchOfStuff = ("Kirk", 1964, true)

/// Lists
// Like a tuple, but more functionality
// Must be of same type
val shipList = List("Enterprise", "Defiant", "Voyager", "Deep Space Nine")

println(shipList(0))
// zero-based

println(shipList.head)
println(shipList.tail)

for (ship <- shipList) {println(ship)}

val backwardShips = shipList.map( (ship: String) => ship.reverse)

for (ship <- backwardShips){println(ship)}

// reduce() ton combine together all the items in a collection using ship
val numberList = List(1,2,3,4,5)
val sum = numberList.reduce( (x: Int, y: Int) => x + y)
println(sum)

/// filter() removes stuff
val iHateFives = numberList.filter( (x: Int) => x != 5)

val ihateThrees = numberList.filter(_ != 3)

/// Concatenate Lists
val moreNumbers = List(6,7,8)
val lostOfNumbers =  numberList ++ moreNumbers 

val reversed = numberList.reverse
val sorted = reversed.sorted
val lotsOfDuplicates = numberList ++ numberList
val distinctValues = lotsOfDuplicates.distinct
val maxValue = numberList.max
val total = numberList.sum
val hasThree = ihateThrees.@@contains(3)

```


#### Short summary: 

empty definition using pc, found symbol in pc: 