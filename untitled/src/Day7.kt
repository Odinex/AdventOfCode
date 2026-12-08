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
    val triples = mutableMapOf<String, Pair<String, String>>()
    val distanceData = mutableMapOf<String, String>()
    readFile("Day7.txt")?.forEachLine {
        val split = it.split(" is ")
        val point = split[0]
        if (split[1].startsWith("at ")) {
            val coordinates = split[1].split(" ")[1].split(",")
            mapIdsToCoordinates[point] = Pair(coordinates[0].toInt(), coordinates[1].toInt())

        } else if (split[1].startsWith(("between "))) {
            val neighbourPoints = split[1].substring(split[1].indexOf("between ") + 8).split(" and ")

            val current = Point(point, mapIdsToCoordinates[point])
            val leftId = neighbourPoints[0]
            val left = Point(leftId, mapIdsToCoordinates[leftId])
            val rightId = neighbourPoints[1]
            var right = Point(rightId, mapIdsToCoordinates[rightId])
            val new = Pair(leftId, rightId)
            triples[point] = new
        } else {
            distanceData[point] = it
        }
    }
    val pointsToDiscover = distanceData.keys.toMutableSet().plus(triples.keys.toMutableSet()).toMutableSet()

    var initPointsToDiscoverSize = pointsToDiscover.size
    var turn = 0
    while (pointsToDiscover.isNotEmpty()) {
        for ((point, pair) in triples) {
            if (pointsToDiscover.contains(point)) {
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
            if (pointsToDiscover.contains(point)) {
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
        if (mapIdsToCoordinates["SHOVEL"] != null) {
            println(mapIdsToCoordinates["SHOVEL"].toString()) // 12663,19080


        }
        turn++
        if (turn % 3 == 0) {
            if (initPointsToDiscoverSize != pointsToDiscover.size) {
                initPointsToDiscoverSize = pointsToDiscover.size
            } else {
                break
            }
        }
    }
    while (areThereDiscovarablePoints(triples, mapIdsToCoordinates, distanceData)) {
        val lef = triples.filter { (p, pair) ->
            mapIdsToCoordinates[p] != null && mapIdsToCoordinates[pair.first] != null && mapIdsToCoordinates[pair.second] == null ||
                    mapIdsToCoordinates[p] != null && mapIdsToCoordinates[pair.second] != null && mapIdsToCoordinates[pair.first] == null ||
                    mapIdsToCoordinates[pair.first] != null && mapIdsToCoordinates[pair.second] != null && mapIdsToCoordinates[p] == null
        }

        for ((p, pair) in lef) {
            val midCoordinates = mapIdsToCoordinates[p]
            val leftCoordinates = mapIdsToCoordinates[pair.first]
            val rightCoordinates = mapIdsToCoordinates[pair.second]
            if (midCoordinates != null && leftCoordinates != null) {
                if (rightCoordinates == null) {
                    val newX = midCoordinates.first * 2 - leftCoordinates.first
                    val newY = midCoordinates.second * 2 - leftCoordinates.second
                    mapIdsToCoordinates[pair.second] = Pair(newX, newY)
                }
            }
            if (midCoordinates != null && rightCoordinates != null) {
                if (leftCoordinates == null) {
                    val newX = midCoordinates.first * 2 - rightCoordinates.first
                    val newY = midCoordinates.second * 2 - rightCoordinates.second
                    mapIdsToCoordinates[pair.first] = Pair(newX, newY)
                }
            }
            if (leftCoordinates != null && rightCoordinates != null) {
                if (midCoordinates == null) {
                    val newX = (leftCoordinates.first + rightCoordinates.first) / 2
                    val newY = (leftCoordinates.second + rightCoordinates.second) / 2
                    mapIdsToCoordinates[p] = Pair(newX, newY)
                }
            }

        }
        val discoverable = distanceData.filter { (p, row) ->
            areThereDistanceDiscoverable(p, row, mapIdsToCoordinates)
        }
        if (discoverable.isNotEmpty()) {
            for ((p, row) in discoverable) {
                val split = row.split(" is ")
                val distanceFromPointData: List<String> = split[1].split(" from ")
                val startPoint = distanceFromPointData[1]
                val startCoordinates = mapIdsToCoordinates[startPoint]
                val pointCoordinates = mapIdsToCoordinates[p]

                val distanceDiffValues = distanceFromPointData[0].split(",")
                val xDiff = distanceDiffValues[0].drop(1).toInt()
                val yDiff = distanceDiffValues[1].drop(1).toInt()
                if (startCoordinates != null) {
                    val newX = if (distanceDiffValues[0].startsWith("+")) {
                        startCoordinates.first + xDiff
                    } else {
                        startCoordinates.first - xDiff
                    }
                    val newY = if (distanceDiffValues[1].startsWith("+")) {
                        startCoordinates.second + yDiff
                    } else {
                        startCoordinates.second - yDiff
                    }
                    mapIdsToCoordinates[p] = Pair(newX, newY)
                } else if (pointCoordinates != null) {
                    val newX = if (distanceDiffValues[0].startsWith("+")) {
                        pointCoordinates.first - xDiff
                    } else {
                        pointCoordinates.first + xDiff
                    }
                    val newY = if (distanceDiffValues[1].startsWith("+")) {
                        pointCoordinates.second - yDiff
                    } else {
                        pointCoordinates.second + yDiff
                    }
                    mapIdsToCoordinates[startPoint] = Pair(newX, newY)
                }
            }
        }

    }
    printMap(mapIdsToCoordinates)
    if (mapIdsToCoordinates["X"] != null) {
        println(mapIdsToCoordinates["X"].toString()) // 12663,19080


    }
}

private fun areThereDiscovarablePoints(
    triples: MutableMap<String, Pair<String, String>>,
    mapIdsToCoordinates: MutableMap<String, Pair<Int, Int>>,
    distanceData: MutableMap<String, String>
): Boolean = areTherePairsDiscoverable(triples, mapIdsToCoordinates) || distanceData.any { (p, row) ->
    areThereDistanceDiscoverable(p, row, mapIdsToCoordinates)
}

private fun areTherePairsDiscoverable(
    triples: MutableMap<String, Pair<String, String>>,
    mapIdsToCoordinates: MutableMap<String, Pair<Int, Int>>
): Boolean = triples.any { (p, pair) ->
    mapIdsToCoordinates[p] != null && mapIdsToCoordinates[pair.first] != null && mapIdsToCoordinates[pair.second] == null ||
            mapIdsToCoordinates[p] != null && mapIdsToCoordinates[pair.second] != null && mapIdsToCoordinates[pair.first] == null ||
            mapIdsToCoordinates[pair.first] != null && mapIdsToCoordinates[pair.second] != null && mapIdsToCoordinates[p] == null

}

fun areThereDistanceDiscoverable(
    p: String,
    row: String,
    mapIdsToCoordinates: MutableMap<String, Pair<Int, Int>>
): Boolean {

    val split = row.split(" is ")
    val distanceFromPointData: List<String> = split[1].split(" from ")
    val startPoint = distanceFromPointData[1]
    val isStartPointDiscovered = mapIdsToCoordinates[startPoint] != null
    val isPointDiscovered = mapIdsToCoordinates[p] != null
    return isStartPointDiscovered && !isPointDiscovered || !isStartPointDiscovered && isPointDiscovered
}

fun printMap(mapIdsToCoordinates: Map<String, Pair<Int, Int>>, maxWidth: Int = 1000) {

    val minX = mapIdsToCoordinates.values.minOf { it.first }
    val maxX = mapIdsToCoordinates.values.maxOf { it.first }
    val minY = mapIdsToCoordinates.values.minOf { it.second }
    val maxY = mapIdsToCoordinates.values.maxOf { it.second }

    val step = maxOf(1, ((maxX.toLong() - minX + maxWidth) / maxWidth).toInt())
    val width = (maxX - minX) / step + 1
    val height = (maxY - minY) / step + 1

    val grid = Array(height) { CharArray(width) { '.' } }
    for ((_, coordinates) in mapIdsToCoordinates) {
        grid[(coordinates.second - minY) / step][(coordinates.first - minX) / step] = 'O'
    }

    println(
        "${mapIdsToCoordinates.size} point(s) found, " +
                "x $minX..$maxX, y $minY..$maxY, 1 char = $step unit(s)"
    )
    for (row in grid) {
        println(row.concatToString())
    }
}

data class Point(val id: String, var coordinates: Pair<Int, Int>? = null)

