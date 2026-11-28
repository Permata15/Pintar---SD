package com.example

import com.example.domain.CurriculumRepository
import com.example.domain.DifficultyTier
import com.example.domain.Subject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun everySubjectAndTierProvidesSixValidQuestions() {
        Subject.entries.forEach { subject ->
            DifficultyTier.entries.forEach { tier ->
                val session = CurriculumRepository.getQuizSession(subject, tier)
                assertEquals("Expected 6 questions for $subject $tier", 6, session.size)
                session.forEach { question ->
                    assertTrue(
                        "Invalid correctIndex for ${question.id}",
                        question.correctIndex in question.options.indices
                    )
                    assertTrue(question.prompt.isNotBlank())
                    assertTrue(question.explanation.isNotBlank())
                }
            }
        }
    }

    @Test
    fun everySubjectHasAudioFlashCards() {
        Subject.entries.forEach { subject ->
            val cards = CurriculumRepository.getFlashCards(subject)
            assertTrue("Expected flashcards for $subject", cards.size >= 4)
        }
    }
}
