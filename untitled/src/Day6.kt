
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
    val mapIdsToWired = mutableMapOf<Int, MutableSet<Int>>()
    readFile("Day6.txt")?.forEachLine {
        val split = it.split("-")
        val id = split[0].toInt()
        ids.add(id)
        mapIdsToWired[id]= split[1].split(",").map { o -> o.toInt()}.toMutableSet()
    }
    mapIdsToWired.forEach { (key, values) ->
        values.forEach { v ->
            mapIdsToWired[v]?.add(key)
        }
    }
    mapIdsToWired.forEach { (key, values) ->
        println(key)
        println(values.toString())
    }

}