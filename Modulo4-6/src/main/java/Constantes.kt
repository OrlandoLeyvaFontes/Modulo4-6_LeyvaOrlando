const val MAX_BOOKS = 5

class Book3(val title: String, val author: String, val year: Int) {

    companion object {
        const val BASE_URL = "https://library.com/books/"
    }

    fun getTitleAuthor(): Pair<String, String> {
        return title to author
    }

    fun getTitleAuthorYear(): Triple<String, String, Int> {
        return Triple(title, author, year)
    }

    fun canBorrow(booksBorrowed: Int): Boolean {
        return booksBorrowed < MAX_BOOKS
    }

    fun printUrl() {
        val url = BASE_URL + title + ".html"
        println(url)
    }
}

fun main() {
    val book3 = Book3("1984", "George Orwell", 1949)

    println(book3.canBorrow(3))
    println(book3.canBorrow(5))

    book3.printUrl()
}