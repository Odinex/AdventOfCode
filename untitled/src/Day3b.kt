import kotlin.math.abs

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val name = "Kotlin"
// the highest quality petrichor possible
    // natural / artificial forests
    // protocols determine arrtificial - evenly spaced - predictable
    // map of # and .
    // count squares with edges #
    // Analyze your map of all the trees in the area. How many squares does the map contain?

    val tagCoordinates = mutableListOf<Pair<Int, Int>>()
    var rowIndex = 0
    readFile("Day3E.txt")?.forEachLine {
        for ((index, char) in it.toCharArray().withIndex()) {
            if(char == '#') {
                tagCoordinates.add(Pair(rowIndex,index))
            }
        }
        rowIndex++
    }
    val squares = mutableSetOf<Set<Pair<Int, Int>>>()
    for (i in 0..< tagCoordinates.size -1 ) {
        val firstPair = tagCoordinates[i]
        for(y in i+1..<tagCoordinates.size) {
            val secondPair = tagCoordinates[y]
            if(firstPair.second >= secondPair.second) {
                continue
            }
            val diff =  abs(secondPair.first - firstPair.first) + abs(secondPair.second - firstPair.second)
            val xDiff = secondPair.first - firstPair.first
            val otherY = firstPair.second - xDiff
            val otherPairs = tagCoordinates.filter { it != firstPair && it != secondPair && it.first > firstPair.first && it.second == otherY }
            val others = tagCoordinates.filter { it != firstPair && it != secondPair}
            for (other in otherPairs) {
                val oDiff = abs(other.first - firstPair.first) + abs(other.second - firstPair.second)
                if(oDiff != diff) {
                    continue
                }
                val matchingX = other.first + (secondPair.first - firstPair.first)
                val matchingY = other.second +  (secondPair.second - firstPair.second)
                val matchingPair = Pair(matchingX, matchingY)
                if(matchingX > secondPair.first  && others.contains(matchingPair)) {

                    val distanceX = abs(secondPair.first - firstPair.first)

                    val distanceY = abs(other.second - firstPair.second)
                    if(distanceY == distanceX) {
                        squares.add(setOf(firstPair, secondPair, other, matchingPair))
                    }
                }
            }
        }
    }
    squares.forEach {
        println(it.toString())
    }
    println(squares.size)


}