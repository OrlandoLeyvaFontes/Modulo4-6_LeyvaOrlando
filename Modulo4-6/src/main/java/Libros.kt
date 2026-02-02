open class Book(val title: String, val author: String) {
    private var currentPage: Int = 0
    open fun readPage() {
        currentPage++
    }
    fun getCurrentPage(): Int = currentPage
}

class eBook(title: String, author: String, val format: String = "text") : Book(title, author) {
    private var wordCount: Int = 0
    override fun readPage() {
        wordCount += 250
    }
    fun getWordCount(): Int = wordCount
}

fun main() {
    val book = Book("1984", "George Orwell")
    book.readPage()
    book.readPage()
    println("Pagina: ${book.getCurrentPage()}")
    val ebook = eBook("Digital Fortress", "Dan Brown")
    ebook.readPage()
    println("Palabras: ${ebook.getWordCount()}")
}