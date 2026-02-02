class Book2(val title: String, val author: String, val year: Int) {

    fun getTitleAuthor(): Pair<String, String> {
        return title to author
    }

    fun getTitleAuthorYear(): Triple<String, String, Int> {
        return Triple(title, author, year)
    }
}

fun main() {
    val allBooks = setOf("Hamlet", "Romeo and Juliet", "Macbeth", "Othello")

    val library = mapOf("William Shakespeare" to allBooks)

    println(library.any { it.value.contains("Hamlet") })

    val moreBooks = mutableMapOf("J.K. Rowling" to "Harry Potter")
    moreBooks.put("George Orwell", "1984")
    println(moreBooks)

    println(moreBooks.getOrPut("Tolkien") { "The Hobbit" })
    println(moreBooks)

    println(moreBooks.getOrPut("J.K. Rowling") { "Fantastic Beasts" })
    println(moreBooks)
}