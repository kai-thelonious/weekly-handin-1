package com.example.lib

import kotlin.collections.filter

// Opgave 1
fun eligibleOrNot(input: Int) {
    if (input >= 18) {
        println("You are eligible to vote!")
    } else {
        println("You are not eligible to vote yet...")
    }
}

fun main() {
    println("Please enter your age")
    val userAge: Int = readln().toInt()
    eligibleOrNot(userAge)
}

// Opgave 2

// Kom til at lave funktionen først hvor den checker en liste i stedet
//fun getMax(list: List<Int>): Int {
//    var max: Int = list[0]
//
//    for (i in 0 until list.size - 1) {
//        val current: Int = list[i]
//        val next: Int = list[i + 1]
//        if (current > max) max = current
//        if (next > max) max = next
//    }
//    return max
//}

fun getMax(one: Int, two: Int, three: Int): Int {
    return if (one > two) {
        if (one > three) one else three
    } else {
        if (two > three) two else three
    }
}

fun getMin(one: Int, two: Int, three: Int): Int {
    return if (one < two) {
        if (one < three) one else three
    } else {
        if (two < three) two else three
    }
}
val max: Int = getMax(1,18,8)
val min : Int = getMin(1,18,-8);

fun main() {
    println(max)
    println(min)
}


// Opgave 3
val testList: List<Int> = listOf(1,4,5,34,2,4,5,22)
fun calculateAvg(list: List<Int>): Double {
    return list.sum().toDouble() / list.size
}
val average: Double = calculateAvg(testList)

fun main() {
    println("The average is $average")
}


// Opgave 4
// Test inputs er lavet af Gemini

// Valid CPR: August 15, 1990
val validCPR: Long = 1508902233L
// Invalid Day: 35th of May
val invalidDayCPR: Long = 3505901122L
// Invalid Month: 12th of the 13th month
val invalidMonthCPR: Long = 1213904455L
// Too Short: Only 8 digits
val tooShortCPR: Long = 12059012L
// Too Long: 11 digits
val tooLongCPR: Long = 12059012345L


fun validOrNot(input: Long): Boolean {
    val cpr: String = input.toString()
    val length: Int = cpr.length
    val firstTwo: Int = cpr.substring(0,2).toInt()
    val middleTwo: Int = cpr.substring(2,4).toInt()

    val condition: Boolean = length == 10 && firstTwo <= 31 && middleTwo <= 12

    println(condition)
    return condition
}

fun main() {
    validOrNot(validCPR)
    validOrNot(invalidDayCPR)
    validOrNot(invalidMonthCPR)
    validOrNot(tooShortCPR)
    validOrNot(tooLongCPR)
}


// Opgave 5
fun fizzBuzz() {
    for (i in 1..100) {
        if (i % 3 == 0 && i % 5 == 0) {
            println("FizzBuzz")
        } else if (i % 3 == 0) {
            println("Fizz")
        } else if (i % 5 == 0) {
            println("Buzz")
        } else {
            println(i)
        }
    }
}

fun main() {
    fizzBuzz()
}


// Opgave 6
val testName: String = "Kai Thelonious Brooklyn Bomholtz"

fun abbreviate(fullName: String) {
    val convertToArray: List<String> = fullName.split(" ")
    val lastName: String = convertToArray.last()

    for ((index, value) in convertToArray.withIndex()) {
        if (index == convertToArray.size - 1) break;
        val initials: Char = value[0]
        print("$initials.")
    }

   print(" $lastName")
}

fun main() {
    abbreviate(testName)
}


// Opgave 7
fun calculateGrade(grade: Int) {
    when (grade) {
        in 90..100 -> println("A")
        in 80..89 -> println("B")
        in 70..79 -> println("C")
        in 60..69 -> println("D")
        in 0..60 -> println("F")
        else -> println("Invalid grade!")
    }
}

fun main() {
    calculateGrade(80)
}


// Opgave 8
// Kom til at lave den uden lambda expression og filter functions først...
//fun filterWordsByLength(list: List<String>, length: Int): List <String> {
//    val newList: MutableList<String> = mutableListOf<String>()
//    var amountOfWords: Int = 0
//    for (word in list) {
//        if (word.length > length) {
//            newList.add(word)
//            amountOfWords++
//        }
//    }
//    println("$amountOfWords words left: ")
//    return newList
//}

// Her er den så med filter function og lambda
val filterWordsByLength: (List<String>, Int) -> List<String> =
    {
        list, length -> list.filter {it.length > length}
    }

val words: List<String> = listOf("Hello", "Kotlin", "Programming", "Computer", "Test", "Hi")

fun main() {
    println(filterWordsByLength(words, 5)
    )
}



// ISBN-10 validator

// Jeg fik Gemini til at lave denne class med forskellige tests som jeg kunne loope igennem i main()
data class IsbnTest(
    val input: String,
    val expected: Boolean,
    val description: String
)

val testCases = listOf(
    IsbnTest("0131511014", true, "Valid: No dashes"),
    IsbnTest("0-306-40615-2", true, "Valid: With dashes"),
    IsbnTest("0-8044-2957-X", true, "Valid: Ending with X"),
    IsbnTest("030640615", false, "Invalid: Too short"),
    IsbnTest("0131511019", false, "Invalid: Bad checksum"),
    IsbnTest("0-306-40615-A", false, "Invalid: Illegal character"),
    IsbnTest("03--0640-6152", false, "Invalid: Dash placement")
)

fun validateISBN(input: String) {
    // Check illegal characters
    if (input.any { it != 'X' && !it.isDigit() && it != '-' }) return println("Illegal characters!")
    // Remove dashes
    val removeDashes: String = input.filter { it != '-'}
    // Check length
    if (removeDashes.length != 10) return println("Wrong length")
    // Calculate the formula
    var sum: Int = 0
    var multiplier: Int = 10;
    removeDashes.forEach {
        sum += if (it == 'X') {
            10 * multiplier
        } else {
            it.digitToInt() * multiplier
        }
        multiplier--
        // println(sum)
        // println(multiplier)
    }
    // println(removeDashes)
    // println(sum % 11)
    // Check if formula result is valid
    val isTrue: Boolean = sum % 11 == 0
    if (isTrue) println("Valid") else println("Invalid")

}

fun main() {
    var index: Int = 1
    testCases.forEach { test ->
        println("Test $index result: ")
        validateISBN(test.input)
        println("Expected result: ")
        println(test.expected)
        println()
        index++
    }
}