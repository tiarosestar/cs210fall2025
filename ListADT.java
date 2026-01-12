/**
 * List Abstract Data Type (ADT) Interface.
 * This interface defines the methods required for a list implementation.
 *  Any different classes that implement this interface will behave exactly the same,
 *  Regardless of the used underlying data structure.
 */
public interface ListADT {

    /**
     * Inserts the specified string at the specified index.
     * Shifts the element currently at that index (if any) and any subsequent elements to the right.
     *
     * @param index The position at which the string should be inserted.
     * @param s The string to be inserted.
     * @return {@code true} if the addition was successful, {@code false} if {@code index < 0} or {@code index > size}.
     */
    public abstract boolean add(int index, String s);




    /**
     * Removes and returns the string at the specified index.
     * Shifts any subsequent elements (if any) to the left.
     *
     * @param index The position of the string to be removed.
     * @return The removed string, or an empty string if {@code index < 0} or {@code index >= size}.
     */
    public abstract String remove(int index);




     /**
     * Removes all elements from the list.
     * The list will be empty after this method is called.
     */
    public abstract void clear();



    /**
     * Returns a string representation of the list with elements separated by the given separator.
     *
     * @param sep The separator string to be used between elements.
     * @return A string representation of the list with elements separated by {@code sep}.
     */
    public abstract String print(String sep);



    /**
     * Retrieves the string at the specified index.
     * Throws an {@code IndexOutOfBoundsException} if the index is out of range.
     *
     * @param index The position of the element to retrieve.
     * @return The string at the specified index.
     * @throws IndexOutOfBoundsException if {@code index < 0} or {@code index >= size}.
     */
    public abstract String getIndex(int index);




    /**
     * Returns the number of elements currently stored in the list.
     *
     * @return The current size of the list.
     */
    public abstract int size();



    /**
     * Determines whether the specified string exists in the list.
     *
     * @param s The string to search for in the list.
     * @return {@code true} if the string is found, {@code false} otherwise.
     */
    public abstract boolean contains(String s);




    /**
     * Returns the index of the first occurrence of the specified string in the list.
     * If the string is not found, this method returns {@code -1}.
     *
     * @param s The string to search for in the list.
     * @return The index of the first occurrence of {@code s}, or {@code -1} if not found.
     */
    public abstract int indexOf(String s);



    /**
     * Replaces the element at the specified position in this list with the given string.
     *
     * @param index The index of the element to replace.
     * @param s The new string to set at the specified position.
     * @return {@code true} if the replacement was successful, {@code false} if {@code index < 0} or {@code index >= size}.
     */
    public abstract boolean set(int index, String s);




    /**
     * Reverses the order of all elements in the list.
     * The first element becomes the last, and the last becomes the first.
     */
    public abstract void reverse();

}
