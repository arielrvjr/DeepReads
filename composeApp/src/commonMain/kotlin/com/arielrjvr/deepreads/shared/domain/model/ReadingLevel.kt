package com.arielrjvr.deepreads.shared.domain.model

enum class ReadingLevel(
    val minWPM: Int,
    val maxWPM: Int
) {
    BEGINNER(
        minWPM = 0,
        maxWPM = 200
    ),
    INTERMEDIATE(
        minWPM = 201,
        maxWPM = 300
    ),
    ADVANCED(
        minWPM = 301,
        maxWPM = 450
    ),
    EXPERT(
        minWPM = 451,
        maxWPM = Int.MAX_VALUE
    );

    companion object {
        fun fromWPM(wpm: Int): ReadingLevel {
            return entries.first { wpm in it.minWPM..it.maxWPM }
        }
    }
}
