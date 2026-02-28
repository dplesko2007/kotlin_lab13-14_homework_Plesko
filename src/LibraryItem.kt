sealed class LibraryItem {
    data class BookItem(val book: Book) : LibraryItem()
    data class MagazineItem(val magazine: Magazine) : LibraryItem()
    data class DVDItem(val dvd: DVD) : LibraryItem()
    val title: String
        get() = when (this) {
            is BookItem -> book.title
            is MagazineItem -> magazine.title
            is DVDItem -> dvd.title
        }
}

