package com.arielrjvr.deepreads.core.data.resources

import deepreads.composeapp.generated.resources.Res
import org.jetbrains.compose.resources.ExperimentalResourceApi

@OptIn(ExperimentalResourceApi::class)
class ResourceTextProvider(
    private val language: String = "es"
) {

    private val textFiles = listOf(
        "files/texts/$language/text_1.txt",
        "files/texts/$language/text_2.txt",
        "files/texts/$language/text_3.txt",
        "files/texts/$language/text_4.txt",
        "files/texts/$language/text_5.txt"
    )

    suspend fun getRandomText(): String {
        val randomFile = textFiles.random()
        return Res.readBytes(randomFile).decodeToString()
    }

    suspend fun getAllTexts(): List<String> {
        return textFiles.map { file ->
            Res.readBytes(file).decodeToString()
        }
    }

    fun getWordList(text: String): List<String> {
        return text.split(Regex("\\s+"))
            .filter { it.isNotBlank() }
            .map { it.trim() }
    }

    fun getWordBlocks(text: String, wordsPerBlock: Int): List<List<String>> {
        val words = getWordList(text)
        return words.chunked(wordsPerBlock)
    }
}
