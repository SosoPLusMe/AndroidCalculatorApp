package com.example.calculator

import kotlin.text.iterator

class StringParser {
    var DLL = ExpressionList()
    fun parse(expression: String){
        var currentNumber = ""
        val operatorList = listOf('X','/','+','-')


        for (char in expression){
            if (char !in operatorList){
                currentNumber += char
            }
            else{
                DLL.addNode(currentNumber)
                DLL.addNode(char.toString())
                currentNumber = ""
            }
        }
        if (currentNumber.isNotEmpty()) {
            DLL.addNode(currentNumber)
        }


    }
}