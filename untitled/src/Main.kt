//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val name = "Kotlin"
    val RED = 'r'
    val YELLOW = 'y'
    val ORANGE = 'o'
    val GREEN = 'g'
    val BLUE = 'b'
    val VIOLET = 'v'

    val config = arrayOf(RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET)
    val road = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv".toCharArray()
    readFile("Day2E.txt")?.forEachLine {
        var chars = it.toCharArray().toMutableList()
        val mutableMap = mutableMapOf<Char, Int>()
        chars.forEach { c ->
            mutableMap[c] = if (mutableMap[c] != null) {
                mutableMap[c]!!.plus(1)
            } else 1
        }
        var index = 0
        var distance = 0
        while (chars.isNotEmpty()) {
            if(index >= road.size){
                index -= road.size
            }
            val element = road[index]
            val currentCharIndex = config.indexOf(element)
            var indexOfChar: Int = -1
            var searchIndex = 0
            while (indexOfChar == -1) {
                var charIndexToSearch = currentCharIndex - searchIndex
                if (charIndexToSearch < 0) {
                    charIndexToSearch = 6 + charIndexToSearch
                }
                indexOfChar = chars.indexOfFirst { c -> config.indexOf(c) == charIndexToSearch }
                if (indexOfChar == -1) {
                    searchIndex++
                } else {
                    val r = charIndexToSearch - currentCharIndex
                    val currentDistance = if(r > 0) r else 6 + r
                    distance+=currentDistance
                    index+= currentDistance
                }
            }
            val c = chars.removeAt(indexOfChar)

        }

        println(distance)
    }


}