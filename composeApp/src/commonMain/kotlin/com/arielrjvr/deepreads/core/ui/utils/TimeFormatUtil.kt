package com.arielrjvr.deepreads.core.ui.utils

/**
 * Utility functions for time formatting
 */

/**
 * Formats seconds into MM:SS format
 * @param seconds Total seconds to format
 * @return Formatted time string in MM:SS format
 */
fun formatTime(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return "$mins:${secs.toString().padStart(2, '0')}"
}
