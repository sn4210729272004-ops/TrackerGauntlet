package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //problem 1 :priority Dispatcher
    for (packageNumber in 1..50) {
        if (packageNumber % 5 == 0 && packageNumber % 3 == 0) {
            println("PriorityExpress")
        } else if (packageNumber % 5 == 0) {
            println("Freight")
        } else if (packageNumber % 3 == 0) {
            println("Express")
        } else {
            println(packageNumber)
        }
    }


    //problem 2 : Waypoints Reverser


    val originalRoute = "HubA -> HubB -> HubC"
    val hubsList = originalRoute.split(" -> ")


    var reversedRoute = ""

    for (element in 0..hubsList.size - 1) {


        val currentHub = hubsList[hubsList.size - 1 - element]

        if (reversedRoute.isEmpty()) {
            reversedRoute = currentHub
        } else {
            reversedRoute = reversedRoute + " -> " + currentHub
        }
    }


    println(reversedRoute)


    //problem 3: Max Weight Filter
    val weight = arrayOf(10.5, 3.2, -1.0, 20.5, -1.0, 25.5)
    var max = 0.0
    for (number in weight) {
        if (number != -1.0) {
            if (number > max) {
                max = number
            }
        } else {
            println("invalid weight")
        }
    }
    println("the maximum decimal number is $max")


    //problem 4:Palindrome Transit Code
    var TransitCode = "LEVel"
    var TransitCodeLoweCase = TransitCode.lowercase()
    var reversedCode = ""
    for(i in 0..TransitCodeLoweCase.length-1){
        reversedCode += TransitCodeLoweCase[TransitCodeLoweCase.length - 1 - i]
    }
    if (TransitCodeLoweCase == reversedCode) {
        println("The code $TransitCode is a palindrome")
    } else {
        println("The code $TransitCode is not a palindrome")
    }

//problem 5: Binary Search
    val Array = arrayOf(1, 4, 5, 8, 20, 25, 30)
    val target = 4
    var low = 0
    var high = Array.size - 1

    while (low <= high) {
        var mid = (low + high) / 2
        var middleElement = Array[mid]

        if (target == middleElement) {
            println("Target $target found at index: $mid")
            break
        }

        if (target > middleElement) {
            low = mid + 1
        }

        if (target < middleElement) {
            high = mid - 1
        }
    }

    println("Time Complexity (Big O): O(log n)")}
