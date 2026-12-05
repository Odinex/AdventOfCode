//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    var result = 0
    readFile("Day4.txt")?.forEachLine {
        val colors = Sstring(it)
        val distinctColors = colors.distinctColors
        if(colors.distinctColors.isEmpty()) {
            result += 1
        } else {
            var testStrings = mutableSetOf<StringBuilder>()
            val split = colors.chars.toCharArray()
            if (!split.contains('?')) {
                testStrings.add(StringBuilder(colors.chars))
            } else {
                val indices = mutableSetOf<Int>()

                split.forEachIndexed { index, s ->
                    if (s == '?') {
                        indices.add(index)
                        val newTestStrings = mutableSetOf<StringBuilder>()
                        distinctColors.forEach { d ->
                            if(testStrings.isNotEmpty()) {
                                testStrings.forEach { t ->
                                    newTestStrings.add(StringBuilder(t.toString() + d))
                                }
                            } else {
                                newTestStrings.add(StringBuilder(d.toString()))
                            }
                        }
                        testStrings.clear()
                        testStrings.addAll(newTestStrings)
                    } else {
                        if(testStrings.isEmpty()) {
                            testStrings.add(StringBuilder())
                        }
                        testStrings.forEach { t -> t.append(s) }
                    }
                }

            }

            println(it)
            var successful = ""
            testStrings.forEach { testString ->
                var currentSuccessfulString = ""
                if(testString.length == 1) {
                    currentSuccessfulString = testString.toString()
                } else {
                    for (i in 1..testString.length) {
                        val substring = testString.substring(0, i)
                        var test = ""
                        while (test.length <= it.length) {
                            test += substring
                        }
                        if (colors.equals(test.substring(0, it.length))) {
                            if (currentSuccessfulString == "" || currentSuccessfulString.length >= substring.length) {
                                currentSuccessfulString = substring
                            }
                        }
                    }
                }
                
                if(currentSuccessfulString != "") {
                    if(successful == "" || successful.length > currentSuccessfulString.length) {
                        successful =currentSuccessfulString 
                    }
                }
            }
            println(successful)
            result += successful.length
        }

    }
    println(result)

}

class Sstring(val chars: String){
    val distinctColors = chars.filter { c -> c != '?' }.toSet()
    override fun equals(other: Any?): Boolean {
        val otherChars = when (other) {
            is String -> {
                other.toCharArray()
            }

            is CharArray -> {
                other
            }

            else -> {
                other.toString().toCharArray()
            }
        }
        val toCharArray = chars.toCharArray()
        if(toCharArray.size != otherChars.size) {
            return false
        } else {
            var isEqual = true
            for( i in chars.indices) {
                if(toCharArray[i] == '?') {
                    continue
                } else {
                    if(toCharArray[i] != otherChars[i]) {
                        isEqual = false
                        break
                    }
                }
            }
            return isEqual
        }
        return super.equals(other)
    }

    override fun hashCode(): Int {
        return javaClass.hashCode()
    }
}
