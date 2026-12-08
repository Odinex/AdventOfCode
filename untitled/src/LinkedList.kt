class LinkedList<T> {
    var head: Node<T>? = null

    var tail: Node<T>? = null

    var size: Int = 0

    // Node Creation
    fun createNode(data: T): Node<T> {
        return Node(data)
    }

    // Insertion at Beginning
    fun insertAtBeginning(data: T) {
        val newNode = createNode(data)
        if (head == null) {
            head = newNode
            tail = newNode
        } else {
            newNode.next = head
            head?.prev = newNode
            head = newNode
        }
        size++
    }

    // Insertion at End
    fun insertAtEnd(data: T) {
        val newNode = createNode(data)
        if (tail == null) {
            head = newNode
            tail = newNode
        } else {
            newNode.prev = tail
            tail?.next = newNode
            tail = newNode
        }
        size++
    }

    // Insertion After Specific Node
    fun insertAfter(prevNode: Node<T>, data: T) {
        if (head == null) return
        val newNode = createNode(data)
        newNode.next = prevNode.next
        newNode.prev = prevNode
        prevNode.next?.prev = newNode
        prevNode.next = newNode
        size++
    }

    // Deletion at Beginning
    fun deleteAtBeginning() {
        if (head == null) return
        head = head?.next
        head?.prev = null
        if (head == null) {
            tail = null
        }
        size--
    }

    // Deletion at End
    fun deleteAtEnd() {
        if (tail == null) return
        tail = tail?.prev
        tail?.next = null
        if (tail == null) {
            head = null
        }
        size--
    }

    // Deletion of a specific node
    fun deleteNode(data: T) {
        var current = head
        while (current != null) {
            if (current.data == data) {
                if (current.prev == null) {
                    deleteAtBeginning()
                } else if (current.next == null) {
                    deleteAtEnd()
                } else {
                    current.prev?.next = current.next
                    current.next?.prev = current.prev
                    size--
                }
                return
            }
            current = current.next
        }
    }

    // Traversing
    fun traverse() {
        var current = head
        while (current != null) {
            print("${current.data} ")
            current = current.next
        }
        println()
    }

    // Searching
    fun search(data: T): Node<T>? {
        var current = head
        while (current != null) {
            if (current.data == data) {
                return current
            }
            current = current.next
        }
        return null
    }

    // Print Linked List
    fun printList() {
        traverse()
    }

    // Track Size of Linked List
    fun getSize(): Int {
        return size
    }
}