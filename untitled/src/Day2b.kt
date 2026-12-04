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
    val road = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv".toCharArray()
    val tagCoordinates = mutableListOf<Pair<Int, Int>>()
    val mapCoordinates = mutableMapOf<Int, MutableList<Int>>()
    var rowIndex = 0
    readFile("Day3E.txt")?.forEachLine {
        mapCoordinates[rowIndex]= mutableListOf()
        for ((index, char) in it.toCharArray().withIndex()) {
            if(char == '#') {
                tagCoordinates.add(Pair(rowIndex,index))
                mapCoordinates[rowIndex]?.add(index)
            }
        }
        rowIndex++
    }
    val squares = mutableSetOf<String>()
    for (i in 0..< mapCoordinates.size -1 ) {
        val ints = mapCoordinates[i]
        for(y in i+1..<mapCoordinates.size) {
            val yColumns = mapCoordinates[y]
            val matching = yColumns?.filter { yC -> ints?.contains(yC) == true }?.distinct()
            if (matching != null) {
                for(m1 in 0..<matching.size - 1) {
                    for(m2 in m1+1..<matching.size) {
                        if(y-i == matching[m2] - matching[m1]) {
                            squares.add("$i$y${matching[m1]}${matching[m2]}")
                        }
                    }
                }
            }
        }

    }

    println(squares.size)


}