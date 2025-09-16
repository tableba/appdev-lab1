package com.example.lab1.data

import com.example.lab1.R
import com.example.lab1.model.Sentence

class Datasource {
    fun loadSentences(): List<Sentence> {
        return listOf(
            Sentence(R.string.sentence1),
            Sentence(R.string.sentence2),
            Sentence(R.string.sentence3),
            Sentence(R.string.sentence4),
            Sentence(R.string.sentence5),
            Sentence(R.string.sentence6),
            Sentence(R.string.sentence7),
            Sentence(R.string.sentence8),
            Sentence(R.string.sentence9),
            Sentence(R.string.sentence10),
        )

    }
}