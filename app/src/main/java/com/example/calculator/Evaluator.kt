package com.example.calculator

class Evaluator {

    fun evaluate(list: ExpressionList): Double {
        var current = list.head
        var result = 0.0
        val operatorList1 = listOf("X","/")
        val operatorList2 = listOf("+","-")
        // PASS 1
        while (current != null) {

            if (current.value in operatorList1){
                val leftNode = current.prev!!
                val rightNode = current.next!!

                val left = leftNode.value.toDouble()
                val right = rightNode.value.toDouble()

                if (current.value == "X"){
                    result = left * right
                }
                if (current.value == "/"){
                    result = left / right
                }



                current.value = result.toString()

                if (leftNode.prev != null) {
                    leftNode.prev!!.next = current
                    current.prev = leftNode.prev
                } else {
                    list.head = current
                    current.prev = null
                }

                if (rightNode.next != null) {
                    rightNode.next!!.prev = current
                    current.next = rightNode.next
                } else {
                    list.tail = current
                    current.next = null
                }


            }
            current = current.next
        }
        // PASS 2
        current = list.head
        result = 0.0

        while (current != null) {

            if (current.value in operatorList2){
                val leftNode = current.prev!!
                val rightNode = current.next!!

                val left = leftNode.value.toDouble()
                val right = rightNode.value.toDouble()

                if (current.value == "+"){
                    result = left + right
                }
                if (current.value == "-"){
                    result = left - right
                }



                current.value = result.toString()

                if (leftNode.prev != null) {
                    leftNode.prev!!.next = current
                    current.prev = leftNode.prev
                } else {
                    list.head = current
                    current.prev = null
                }

                if (rightNode.next != null) {
                    rightNode.next!!.prev = current
                    current.next = rightNode.next
                } else {
                    list.tail = current
                    current.next = null
                }


            }
            current = current.next
        }


        return list.head!!.value.toDouble()
    }
}