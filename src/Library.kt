class Library<T> {
    private val items: MutableList<T> = mutableListOf()
    fun addItem(item: T) {
        items.add(item)
    }
    fun removeItem(item: T): Boolean {
        return items.remove(item)
    }
    fun getItems(): List<T> = items.toList()
    fun getSize(): Int = items.size
}