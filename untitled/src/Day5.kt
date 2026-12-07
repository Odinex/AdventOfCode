import java.util.Collections

val transformRegex = Regex("\\d+->\\d+")
val multiplyRegex = Regex("\\*\\d+")
val divideRegex = Regex("/\\d+")
fun main() {
    val name = "Kotlin"

    val tagCoordinates = mutableListOf<Pair<Int, Int>>()
    var rowIndex = 0
    readFile("Day5e.txt")?.forEachLine {
        var index = 0;
        var current = 0;
        val allButtons = mutableSetOf<String>()
        while(it.indexOf('[', index) != -1) {
            index = it.indexOf('[', index)
            val endIndex = it.indexOf(']', index)
            val currentInput = it.substring(index+1, endIndex)
            allButtons.add(currentInput)

            index = endIndex
        }

        val allNumbers = mutableSetOf(0)
        val map = mutableMapOf<Int, String>()
        allButtons.filter { b->  isNumeric(b) ||
                Regex("\\d+->\\d+").containsMatchIn(b) && b.split("->")[0] == "0" }.forEach { first ->

            allButtons.forEach { second ->
                allButtons.forEach { third ->

                    val firstResult = calculateValue(first, 0)
                    map[firstResult] = first
                    if(firstResult == 94) {

                        println(firstResult)
                    }
                    allNumbers.add(firstResult)
                    val secondResult = calculateValue(second, firstResult)
                    if(secondResult == 94) {
                        println(secondResult)
                    }
                    map[secondResult] = "$first,$second"
                    allNumbers.add(secondResult)

                    val thirdResult = calculateValue(third, secondResult)
                    if(thirdResult == 94) {
                        println(thirdResult)
                    }
                    map[thirdResult] = "$first,$second, $third"
                    allNumbers.add(thirdResult)


                }
            }
        }
        val moreNumbers = mutableSetOf(0)

        calc(0, moreNumbers, allButtons)

        println(allNumbers.sum())
        println(moreNumbers.sorted().toString())
        println(moreNumbers.sum())
// 16053 is too low
    }

}
fun calc(current: Int, set: MutableSet<Int>, allButtons: Set<String>) {

    allButtons.forEach { b ->
        val calculatedValue = calculateValue(b, current)
        if(calculatedValue < 10000) {
            if(!set.contains(calculatedValue)) {
                set.add(calculatedValue)
                calc(calculatedValue, set, allButtons)
            }
        } else {

        }
        // 43671580 too low
    }


}
fun isNumeric(str: String): Boolean = str
    .removePrefix("-")
    .removePrefix("+")
    .all { it in '0'..'9' }

private fun calculateValue(currentInput: String, current: Int): Int {
    var current1 = current
    if (transformRegex.containsMatchIn(currentInput)) {
        val split = currentInput.split("->")
        current1 = replace(current1, split[0], split[1]).toInt()
    } else if (multiplyRegex.containsMatchIn(currentInput)) {
        current1 = multiply(current1, currentInput.substringAfter("*"))
    } else if (divideRegex.containsMatchIn(currentInput)) {
        current1 = divide(current1, currentInput.substringAfter("/").toInt())
    } else if (currentInput.contains("oct")) {
        current1 = turnIntoOctal(current1).toInt()
    } else if (currentInput.contains("bksp")) {
        current1 = removeRightmostDigit(current1)
    } else if (isNumeric(currentInput)) {
        current1 = push(current1.toString(), currentInput).toInt()
    }
    return current1
}

fun push(current: String, value: String): String {
    return if(current == "0") {
         value
    } else {
        "$current$value"
    }
}

fun multiply(current: Int, value: String): Int {
    return current * value.toInt()
}

fun divide(current: Int, value: Int): Int {
    return current/value
}
fun turnIntoOctal(current: Int): String {
    return current.toString(8)
}

fun removeRightmostDigit(current: Int): Int {
    val dropLast = current.toString().dropLast(1)
    return if(dropLast.isBlank()) {
        0
    } else {
        dropLast.toInt()
    }
}
fun replace(current: Int, initDigit: String, newDigit: String): String {
    return current.toString().replace(initDigit, newDigit)
}
