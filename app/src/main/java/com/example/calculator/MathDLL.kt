package com.example.calculator

class MathDLL {

    fun evaluate(expression: String): Double{
        var parser = StringParser()
        parser.parse(expression)

        var evaluator = Evaluator()
        var final = evaluator.evaluate(parser.DLL)
        println(final)
        return final
    }
}