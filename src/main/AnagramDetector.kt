package main

class AnagramDetector {

    fun areAnagrams(first: String, second: String): Boolean {
        val firstSorted = first.toList().sorted();
        val secondSorted = second.toList().sorted();

        return firstSorted == secondSorted;
    }
}

