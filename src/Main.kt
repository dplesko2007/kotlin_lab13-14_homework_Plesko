fun sortByTitle(items: List<LibraryItem>): List<LibraryItem> {
    return items.sortedBy { it.title }
}
fun groupByAuthor(books: List<Book>): Map<String, List<Book>> {
    return books.groupBy { it.author }
}
fun calculateTotalDuration(dvds: List<DVD>): Int {
    return dvds.fold(0) { total, dvd -> total + dvd.duration }
}

fun main() {
    val bookLibrary = Library<Book>()
    val magazineLibrary = Library<Magazine>()
    val dvdLibrary = Library<DVD>()
    bookLibrary.addItem(Book("Мастер и Маргарита", "Булгаков М.А.", 1967,
        "1"))
    bookLibrary.addItem(Book("Преступление и наказание", "Достоевский Ф.М.",
        1866, "2"))
    bookLibrary.addItem(Book("Война и мир", "Толстой Л.Н.", 1869, "3"))
                bookLibrary.addItem(Book("Идиот", "Достоевский Ф.М.", 1868, "4"))
                    magazineLibrary.addItem(Magazine("National Geographic", 5, "May"))
                    magazineLibrary.addItem(Magazine("Forbes", 3, "March"))
                    dvdLibrary.addItem(DVD("Интерстеллар", "Кристофер Нолан", 169))
                    dvdLibrary.addItem(DVD("Начало", "Кристофер Нолан", 148))
                    dvdLibrary.addItem(DVD("1+1", "Оливье Накаш", 112))
                    println("Книги Достоевского")
            val groupedBooks = groupByAuthor(bookLibrary.getItems())
                groupedBooks["Достоевский Ф.М."]?.forEach { println(it.title) }
                println("Все элементы отсортированы по названию")
        val allItems = bookLibrary.getItems().map { LibraryItem.BookItem(it) } +
            magazineLibrary.getItems().map { LibraryItem.MagazineItem(it) } +
            dvdLibrary.getItems().map { LibraryItem.DVDItem(it) }
            sortByTitle(allItems).forEach { println(it.title) }
            println("Суммарная длительность DVD")
        val total = calculateTotalDuration(dvdLibrary.getItems())
    println("Итого: $total минут")
}
