const val MAX_BOOKS2 = 5

class Book4(val title: String, val author: String, val year: Int, var pages: Int) {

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
        return booksBorrowed < MAX_BOOKS2
    }

    fun printUrl() {
        val url = BASE_URL + title + ".html"
        println(url)
    }
}

fun Book4.weight(): Double {
    return pages * 1.5
}

fun Book4.tornPages(pagesTorn: Int) {
    if (pages >= pagesTorn) {
        pages -= pagesTorn
    } else {
        pages = 0
    }
}

class Puppy {
    fun playWithBook(book: Book4) {
        val tornPages = (1..book.pages).random()
        book.tornPages(tornPages)
        println("El cachorro arranco $tornPages paginas. Quedan ${book.pages} paginas.")
    }
}

fun main() {
    val book4 = Book4("1984", "George Orwell", 1949, 328)
    println("Peso inicial: ${book4.weight()} gramos")

    val puppy = Puppy()

    while (book4.pages > 0) {
        puppy.playWithBook(book4)
    }

    println("El libro ya no tiene paginas!")
}