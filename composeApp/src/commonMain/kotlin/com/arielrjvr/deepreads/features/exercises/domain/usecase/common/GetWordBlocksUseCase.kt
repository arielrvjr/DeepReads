package com.arielrjvr.deepreads.features.exercises.domain.usecase.common

import com.arielrjvr.deepreads.shared.domain.repository.TextRepository

class GetWordBlocksUseCase(
    private val repository: TextRepository
) {
    operator fun invoke(text: String, wordsPerBlock: Int): List<List<String>> {
        return repository.getWordBlocks(text, wordsPerBlock)
    }
}
