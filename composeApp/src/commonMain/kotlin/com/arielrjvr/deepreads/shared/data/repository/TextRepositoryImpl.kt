package com.arielrjvr.deepreads.shared.data.repository

import com.arielrjvr.deepreads.core.data.resources.ResourceTextProvider
import com.arielrjvr.deepreads.shared.domain.repository.TextRepository

class TextRepositoryImpl(
    private val resourceTextProvider: ResourceTextProvider
) : TextRepository {

    override suspend fun getRandomText(): String {
        return resourceTextProvider.getRandomText()
    }

    override suspend fun getAllTexts(): List<String> {
        return resourceTextProvider.getAllTexts()
    }

    override fun getWordList(text: String): List<String> {
        return resourceTextProvider.getWordList(text)
    }

    override fun getWordBlocks(text: String, wordsPerBlock: Int): List<List<String>> {
        return resourceTextProvider.getWordBlocks(text, wordsPerBlock)
    }
}
