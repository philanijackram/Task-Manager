package com.jacks_lan.thetodolistapp.play_ground


import junit.framework.TestCase.assertEquals
import org.junit.BeforeClass
import org.junit.Test

class PlayGroundTest {

    companion object {
        @BeforeClass
        @JvmStatic
        fun setup() {
            println("Running CalculatorTest")
        }
    }


    @Test
    fun testAdd() {
        println("Running Test Add")
        val calculator = PlayGround()
        val result = calculator.add(2, 3)
        assertEquals(5, result)
    }

    @Test
    fun testStringReversal() {
        println("Running Test String Reversal")
        val input = "Hii"
        val expectedOutput = "iiH"
        val actualOutput = PlayGround().reverseString(input)
        assertEquals(expectedOutput, actualOutput)
    }

    @Test
    fun testGreetMe() {
        println("Running Test Greeting")
        val name = "Jack"
        val expectedOutput = "Hello Jack"
        val actualOutput = PlayGround().greetMe(name)
        assertEquals(expectedOutput, actualOutput)
    }

}
