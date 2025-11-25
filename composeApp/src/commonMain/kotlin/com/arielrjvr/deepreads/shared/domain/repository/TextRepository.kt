package com.arielrjvr.deepreads.shared.domain.repository

interface TextRepository {
    suspend fun getRandomText(): String
    suspend fun getAllTexts(): List<String>
    fun getWordList(text: String): List<String>
    fun getWordBlocks(text: String, wordsPerBlock: Int): List<List<String>>
}
