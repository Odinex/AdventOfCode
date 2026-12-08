fun main() {
    val name = "Kotlin"
    //7-8
    //6-9,8
    //1-4,6
    //5-7,6,2
    //9-2,4
    //3-1
    //8-3

    val ids = mutableSetOf<Int>()
    val mapIdsToCoordinates = mutableMapOf<String, Pair<Int, Int>>()
    val triples = mutableMapOf<String,Pair<String,String>>()
    val distanceData = mutableMapOf<String, String>()
    readFile("Day7.txt")?.forEachLine {
        val split = it.split(" is ")
        val point = split[0]
        if(split[1].startsWith("at ")) {
            val coordinates = split[1].split(" ")[1].split(",")
            mapIdsToCoordinates[point] = Pair(coordinates[0].toInt(), coordinates[1].toInt())

        } else if(split[1].startsWith(("between "))) {
            val neighbourPoints = split[1].substring(split[1].indexOf("between ") + 8).split(" and ")

            val current = Point(point, mapIdsToCoordinates[point])
            val leftId = neighbourPoints[0]
            val left = Point(leftId, mapIdsToCoordinates[leftId])
            val rightId = neighbourPoints[1]
            var right = Point(rightId, mapIdsToCoordinates[rightId])
            val new = Pair( leftId,rightId)
            triples[point] = new
        } else {
            distanceData[point] = it
        }
    }
    val pointsToDiscover = distanceData.keys.toMutableSet().plus(triples.keys.toMutableSet()).toMutableSet()
    while (pointsToDiscover.isNotEmpty()) {
        for ((point, pair) in triples) {
            if(pointsToDiscover.contains(point)) {
                val leftCoordinates = mapIdsToCoordinates[pair.first]
                val rightCoordinates = mapIdsToCoordinates[pair.second]
                if (leftCoordinates != null && rightCoordinates != null) {
                    val newX = (leftCoordinates.first + rightCoordinates.first) / 2
                    val newY = (leftCoordinates.second + rightCoordinates.second) / 2
                    mapIdsToCoordinates[point] = Pair(newX, newY)
                    pointsToDiscover.remove(point)
                }
            }
        }
        for ((point, row) in distanceData) {
            if(pointsToDiscover.contains(point)) {
                val split = row.split(" is ")
                val distanceFromPointData: List<String> = split[1].split(" from ")
                val distanceDiffValues = distanceFromPointData[0].split(",")
                val startPoint = distanceFromPointData[1]
                val startCoordinates = mapIdsToCoordinates[startPoint] ?: continue

                val xDiff = distanceDiffValues[0].drop(1).toInt()
                val newX = if (distanceDiffValues[0].startsWith("+")) {
                    startCoordinates.first + xDiff
                } else {
                    startCoordinates.first - xDiff
                }
                val yDiff = distanceDiffValues[1].drop(1).toInt()
                val newY = if (distanceDiffValues[1].startsWith("+")) {
                    startCoordinates.second + yDiff
                } else {
                    startCoordinates.second - yDiff
                }
                mapIdsToCoordinates[point] = Pair(newX, newY)
                pointsToDiscover.remove(point)
            } else {
                continue
            }
        }
        if(mapIdsToCoordinates["SHOVEL"]!= null) {
            println(mapIdsToCoordinates["SHOVEL"].toString()) // 12663,19080
            break

        }
    }


}

data class Point(val id: String, var coordinates: Pair<Int,Int>? = null)

