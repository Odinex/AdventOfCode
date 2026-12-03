//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val name = "Kotlin"
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    // 6 - create, tank , box , bin  are labeled with the ID number of the type of thing they contain
    // a list of numbers
    // numbers are undefined
    // contraptions , gizmos, apparatuses are a lot
    // identify three most common ids in the list

    val numbers = Array<Int>(1000) { 0}
    readFile("Day1.txt")?.forEachLine {
        val number = it.toInt()
        val value = numbers.getOrElse(number) { 0 }
        numbers[number] = value + 1
    }
    var top3 = mutableListOf<Pair<Int, Int>>()

    numbers.forEachIndexed { index, i ->
        if(i > 0) {
            top3.add(Pair(index, i))
        }
    }
    top3.sortBy { it.second }
    top3 = top3.subList(0, 3)

    val fold = top3.fold(1) { acc, i -> acc * i.first }
    println(fold)
}