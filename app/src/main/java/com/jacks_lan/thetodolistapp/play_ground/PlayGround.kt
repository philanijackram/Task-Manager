package com.jacks_lan.thetodolistapp.play_ground


class PlayGround {
    fun add(a: Int, b: Int): Int {
        return a + b
    }

    fun reverseString(input: String): String {
        val reversedString = input.reversed()
        return reversedString
    }

    fun greetMe(name:String):String{
        return "Hello $name"
    }
}