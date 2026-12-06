package main

class AnagramDetector {

    fun areAnagrams(first: String, second: String): Boolean {
        if(first==second) {
            return false;
        }

        val firstSorted = first.toList().sorted()
        val secondSorted = second.toList().sorted()

        return firstSorted == secondSorted
    }
}

