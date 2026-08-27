package com.example.calculator

class ExpressionList {
    var head: Node? = null
    var tail: Node? = null

    fun addNode(value: String){
        val newNode = Node(value)
        if(head == null){
            head = newNode
            tail = newNode
            return
        }
        tail!!.next = newNode
        newNode.prev = tail
        tail = newNode
    }
}